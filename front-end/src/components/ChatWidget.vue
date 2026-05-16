<template>
  <div class="chat-widget">
    <!-- Collapsed: floating button -->
    <button v-if="!open" class="chat-fab" @click="open = true" aria-label="Chat with AI">
      <svg viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="1.5">
        <path d="M21 15a2 2 0 0 1-2 2H7l-4 4V5a2 2 0 0 1 2-2h14a2 2 0 0 1 2 2z"/>
      </svg>
    </button>

    <!-- Expanded: chat panel -->
    <div v-else class="chat-panel">
      <div class="chat-header">
        <div class="chat-header-info">
          <span class="chat-title">// ask tom's ai</span>
          <span class="chat-subtitle">powered by claude</span>
        </div>
        <button class="chat-close" @click="open = false">✕</button>
      </div>

      <div class="chat-messages" ref="messagesEl">
        <div v-if="messages.length === 0" class="chat-empty">
          Ask me anything about Tom's projects, skills, or experience.
        </div>
        <div
          v-for="(msg, i) in messages"
          :key="i"
          :class="['chat-msg', msg.role]"
        >
          <span class="msg-label">{{ msg.role === 'user' ? 'you' : 'ai' }}</span>
          <p class="msg-text">{{ msg.text }}</p>
        </div>
        <div v-if="loading" class="chat-msg assistant">
          <span class="msg-label">ai</span>
          <p class="msg-text typing-dots"><span>.</span><span>.</span><span>.</span></p>
        </div>
      </div>

      <form class="chat-input-row" @submit.prevent="send">
        <input
          v-model="input"
          placeholder="type a message…"
          :disabled="loading"
          autocomplete="off"
          ref="inputEl"
        />
        <button type="submit" :disabled="loading || !input.trim()">→</button>
      </form>
    </div>
  </div>
</template>

<script setup>
import { ref, watch, nextTick } from 'vue'
import axios from 'axios'

const open       = ref(false)
const input      = ref('')
const loading    = ref(false)
const messages   = ref([])
const messagesEl = ref(null)
const inputEl    = ref(null)

watch(open, async (val) => {
  if (val) {
    await nextTick()
    inputEl.value?.focus()
  }
})

async function send() {
  const text = input.value.trim()
  if (!text || loading.value) return

  messages.value.push({ role: 'user', text })
  input.value = ''
  loading.value = true
  await scrollToBottom()

  try {
    const { data } = await axios.post('/api/ai/chat', { message: text })
    messages.value.push({ role: 'assistant', text: data.reply })
  } catch {
    messages.value.push({ role: 'assistant', text: 'Sorry, something went wrong. Please try again.' })
  } finally {
    loading.value = false
    await scrollToBottom()
  }
}

async function scrollToBottom() {
  await nextTick()
  if (messagesEl.value) {
    messagesEl.value.scrollTop = messagesEl.value.scrollHeight
  }
}
</script>

<style scoped>
.chat-widget {
  position: fixed;
  bottom: 28px;
  right: 28px;
  z-index: 500;
}

/* Floating button */
.chat-fab {
  width: 52px;
  height: 52px;
  border-radius: 50%;
  background: var(--text, #fff);
  border: none;
  cursor: pointer;
  display: flex;
  align-items: center;
  justify-content: center;
  box-shadow: 0 4px 20px rgba(0,0,0,0.4);
  transition: transform 0.2s, opacity 0.2s;
}
.chat-fab:hover { transform: scale(1.08); }
.chat-fab svg {
  width: 22px;
  height: 22px;
  color: var(--bg, #000);
}

/* Chat panel */
.chat-panel {
  width: 320px;
  height: 460px;
  background: #0d0d0d;
  border: 1px solid #2a2a2a;
  display: flex;
  flex-direction: column;
  box-shadow: 0 8px 40px rgba(0,0,0,0.6);
}

.chat-header {
  display: flex;
  align-items: center;
  justify-content: space-between;
  padding: 0.85rem 1rem;
  border-bottom: 1px solid #2a2a2a;
  flex-shrink: 0;
}

.chat-header-info {
  display: flex;
  flex-direction: column;
  gap: 2px;
}

.chat-title {
  font-family: var(--font-mono, monospace);
  font-size: 0.8rem;
  color: #fff;
}

.chat-subtitle {
  font-family: var(--font-mono, monospace);
  font-size: 0.65rem;
  color: #555;
}

.chat-close {
  background: none;
  border: none;
  color: #555;
  cursor: pointer;
  font-size: 0.85rem;
  padding: 0.2rem 0.3rem;
  transition: color 0.2s;
}
.chat-close:hover { color: #fff; }

/* Messages */
.chat-messages {
  flex: 1;
  overflow-y: auto;
  padding: 1rem;
  display: flex;
  flex-direction: column;
  gap: 0.85rem;
  scrollbar-width: thin;
  scrollbar-color: #2a2a2a transparent;
}

.chat-empty {
  font-family: var(--font-mono, monospace);
  font-size: 0.75rem;
  color: #444;
  text-align: center;
  margin: auto;
  line-height: 1.6;
}

.chat-msg {
  display: flex;
  flex-direction: column;
  gap: 3px;
  max-width: 88%;
}

.chat-msg.user    { align-self: flex-end; align-items: flex-end; }
.chat-msg.assistant { align-self: flex-start; align-items: flex-start; }

.msg-label {
  font-family: var(--font-mono, monospace);
  font-size: 0.62rem;
  color: #444;
  letter-spacing: 0.05em;
}

.msg-text {
  font-family: var(--font-mono, monospace);
  font-size: 0.8rem;
  line-height: 1.55;
  padding: 0.55rem 0.75rem;
  margin: 0;
  white-space: pre-wrap;
  word-break: break-word;
}

.chat-msg.user .msg-text {
  background: #1e1e1e;
  color: #fff;
  border: 1px solid #2a2a2a;
}

.chat-msg.assistant .msg-text {
  background: transparent;
  color: #bbb;
  border: 1px solid #1e1e1e;
}

/* Typing dots */
.typing-dots span {
  display: inline-block;
  animation: blink 1.2s infinite;
  font-size: 1rem;
}
.typing-dots span:nth-child(2) { animation-delay: 0.2s; }
.typing-dots span:nth-child(3) { animation-delay: 0.4s; }

@keyframes blink {
  0%, 80%, 100% { opacity: 0.2; }
  40%           { opacity: 1; }
}

/* Input row */
.chat-input-row {
  display: flex;
  border-top: 1px solid #2a2a2a;
  flex-shrink: 0;
}

.chat-input-row input {
  flex: 1;
  background: transparent;
  border: none;
  color: #fff;
  font-family: var(--font-mono, monospace);
  font-size: 0.8rem;
  padding: 0.75rem 1rem;
  outline: none;
}

.chat-input-row input::placeholder { color: #444; }
.chat-input-row input:disabled     { opacity: 0.5; }

.chat-input-row button {
  background: none;
  border: none;
  border-left: 1px solid #2a2a2a;
  color: #555;
  font-family: var(--font-mono, monospace);
  font-size: 1rem;
  padding: 0 1rem;
  cursor: pointer;
  transition: color 0.2s;
}
.chat-input-row button:hover:not(:disabled) { color: #fff; }
.chat-input-row button:disabled             { opacity: 0.3; cursor: not-allowed; }
</style>
