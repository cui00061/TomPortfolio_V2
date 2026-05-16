<template>
  <div class="login-page">
    <form class="login-box" @submit.prevent="handleLogin">
      <div class="login-title">// admin</div>

      <div class="login-field">
        <label>username</label>
        <input v-model="username" type="text" autocomplete="username" required />
      </div>

      <div class="login-field">
        <label>password</label>
        <input v-model="password" type="password" autocomplete="current-password" required />
      </div>

      <div v-if="error" class="login-error">{{ error }}</div>

      <button type="submit" :disabled="loading">
        {{ loading ? 'signing in…' : 'sign in →' }}
      </button>
    </form>
  </div>
</template>

<script setup>
import { ref } from 'vue'
import { useRouter } from 'vue-router'
import axios from 'axios'

const router   = useRouter()
const username = ref('')
const password = ref('')
const loading  = ref(false)
const error    = ref('')

async function handleLogin() {
  loading.value = true
  error.value   = ''
  try {
    const { data } = await axios.post('/api/auth/login', {
      username: username.value,
      password: password.value,
    })
    localStorage.setItem('admin_token', data.token)
    router.push('/admin')
  } catch {
    error.value = 'Invalid credentials.'
  } finally {
    loading.value = false
  }
}
</script>

<style scoped>
.login-page {
  min-height: 100vh;
  background: var(--bg);
  display: flex;
  align-items: center;
  justify-content: center;
}

.login-box {
  width: 100%;
  max-width: 360px;
  padding: 2.5rem;
  border: 1px solid #2a2a2a;
  display: flex;
  flex-direction: column;
  gap: 1.25rem;
}

.login-title {
  font-family: var(--font-mono);
  font-size: 1rem;
  color: var(--text-muted, #666);
  margin-bottom: 0.5rem;
}

.login-field {
  display: flex;
  flex-direction: column;
  gap: 0.4rem;
}

.login-field label {
  font-family: var(--font-mono);
  font-size: 0.75rem;
  color: var(--text-muted, #666);
  text-transform: lowercase;
  letter-spacing: 0.05em;
}

.login-field input {
  background: #111;
  border: 1px solid #2a2a2a;
  color: #fff;
  font-family: var(--font-mono);
  font-size: 0.9rem;
  padding: 0.6rem 0.75rem;
  outline: none;
  transition: border-color 0.2s;
}

.login-field input:focus {
  border-color: #555;
}

.login-error {
  font-family: var(--font-mono);
  font-size: 0.8rem;
  color: #e05555;
}

button {
  background: var(--text);
  color: var(--bg);
  border: none;
  font-family: var(--font-mono);
  font-size: 0.85rem;
  padding: 0.7rem 1rem;
  cursor: pointer;
  transition: opacity 0.2s;
  margin-top: 0.25rem;
}

button:disabled {
  opacity: 0.5;
  cursor: not-allowed;
}
</style>
