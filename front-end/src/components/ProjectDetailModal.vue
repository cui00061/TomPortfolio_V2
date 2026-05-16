<template>
  <Teleport to="body">
    <Transition name="backdrop">
      <div v-if="show" class="modal-backdrop" @click.self="emit('close')">
        <div class="modal-panel" role="dialog" aria-modal="true">

          <div class="modal-header">
            <div>
              <div class="modal-num">Project {{ project.num }}</div>
              <h2 class="modal-title">{{ project.title }}</h2>
            </div>
            <button class="modal-close" @click="emit('close')">✕</button>
          </div>

          <div v-if="tabs.length > 1" class="modal-tabs">
            <button
              v-for="tab in tabs"
              :key="tab.id"
              :class="['tab-btn', { active: activeTab === tab.id }]"
              @click="activeTab = tab.id"
            >{{ tab.label }}</button>
          </div>

          <div class="modal-body">
            <div v-if="activeTab === 'overview'" class="body-text">
              {{ project.overview || project.desc }}
            </div>

            <div v-else-if="activeTab === 'whatBuilt'" class="body-text">
              {{ project.whatBuilt }}
            </div>

            <div v-else-if="activeTab === 'tech'">
              <div class="tech-tags">
                <span v-for="tag in project.tags" :key="tag" class="tech-tag">{{ tag }}</span>
              </div>
              <p v-if="project.techDetails" class="body-text tech-prose">{{ project.techDetails }}</p>
            </div>

            <div v-else-if="activeTab === 'whatLearned'" class="body-text">
              {{ project.whatLearned }}
            </div>

            <div v-else-if="activeTab === 'additionalInfo'">
              <div v-if="project.additionalInfo" class="body-text">{{ project.additionalInfo }}</div>
              <a
                v-if="project.link && project.link !== '#'"
                :href="project.link"
                :target="project.external ? '_blank' : undefined"
                class="visit-btn"
              >{{ project.linkText || 'Visit Project' }} →</a>
            </div>
          </div>

        </div>
      </div>
    </Transition>
  </Teleport>
</template>

<script setup>
import { ref, computed, watch, onMounted, onUnmounted } from 'vue'

const props = defineProps({
  show:    { type: Boolean, default: false },
  project: { type: Object,  default: () => ({}) },
})
const emit = defineEmits(['close'])

const tabs = computed(() => {
  const p = props.project
  const t = []
  if (p.overview || p.desc)              t.push({ id: 'overview',      label: 'Overview' })
  if (p.whatBuilt)                        t.push({ id: 'whatBuilt',     label: 'What I Built' })
  if (p.tags?.length || p.techDetails)    t.push({ id: 'tech',          label: 'Tech Used' })
  if (p.whatLearned)                      t.push({ id: 'whatLearned',   label: 'What I Learned' })
  if (p.additionalInfo || (p.link && p.link !== '#')) t.push({ id: 'additionalInfo', label: 'Additional Info' })
  return t
})

const activeTab = ref('')

watch(() => props.show, (val) => {
  if (val) activeTab.value = tabs.value[0]?.id ?? ''
})

function onKeyDown(e) {
  if (e.key === 'Escape' && props.show) emit('close')
}
onMounted(()  => document.addEventListener('keydown', onKeyDown))
onUnmounted(() => document.removeEventListener('keydown', onKeyDown))
</script>

<style scoped>
.modal-backdrop {
  position: fixed; inset: 0;
  background: rgba(0, 0, 0, 0.75);
  display: flex; align-items: center; justify-content: center;
  z-index: 600;
  padding: 24px;
}

.modal-panel {
  width: 100%; max-width: 680px; max-height: 80vh;
  background: #0d0d0d;
  border: 1px solid #2a2a2a;
  box-shadow: 0 16px 60px rgba(0, 0, 0, 0.7);
  display: flex; flex-direction: column;
  overflow: hidden;
}

/* GPU-composited transitions — opacity + transform only */
.backdrop-enter-active,
.backdrop-leave-active {
  transition: opacity 0.25s ease;
}
.backdrop-enter-from,
.backdrop-leave-to {
  opacity: 0;
}
.backdrop-enter-active .modal-panel,
.backdrop-leave-active .modal-panel {
  transition: opacity 0.25s ease, transform 0.25s ease;
}
.backdrop-enter-from .modal-panel,
.backdrop-leave-to .modal-panel {
  opacity: 0;
  transform: translateY(24px);
}

/* Header */
.modal-header {
  display: flex; align-items: flex-start; justify-content: space-between;
  padding: 1.25rem 1.5rem;
  border-bottom: 1px solid #2a2a2a;
  flex-shrink: 0;
}
.modal-num {
  font-family: var(--font-mono, monospace);
  font-size: 0.65rem; letter-spacing: 0.1em; text-transform: uppercase;
  color: #555; margin-bottom: 6px;
}
.modal-title {
  font-family: var(--font-display, sans-serif);
  font-size: clamp(1.1rem, 3vw, 1.5rem);
  font-weight: 800; letter-spacing: -0.02em;
  color: #fff; margin: 0;
}
.modal-close {
  background: none; border: none;
  color: #555; cursor: pointer;
  font-size: 0.9rem; padding: 0.2rem 0.4rem;
  transition: color 0.2s; flex-shrink: 0; margin-left: 12px;
}
.modal-close:hover { color: #fff; }

/* Tabs */
.modal-tabs {
  display: flex;
  border-bottom: 1px solid #2a2a2a;
  flex-shrink: 0; overflow-x: auto;
  scrollbar-width: none;
}
.modal-tabs::-webkit-scrollbar { display: none; }

.tab-btn {
  background: none; border: none; border-bottom: 2px solid transparent;
  color: #555; cursor: pointer;
  font-family: var(--font-mono, monospace); font-size: 0.72rem;
  letter-spacing: 0.04em; padding: 0.75rem 1.1rem;
  white-space: nowrap;
  transition: color 0.2s, border-color 0.2s;
  margin-bottom: -1px;
}
.tab-btn:hover  { color: #bbb; }
.tab-btn.active { color: #fff; border-bottom-color: #fff; }

/* Body */
.modal-body {
  flex: 1; overflow-y: auto;
  padding: 1.5rem;
  scrollbar-width: thin; scrollbar-color: #2a2a2a transparent;
}

.body-text {
  font-family: var(--font-mono, monospace);
  font-size: 0.82rem; line-height: 1.75;
  color: #bbb; white-space: pre-wrap; word-break: break-word;
  margin: 0;
}

/* Tech Used tab */
.tech-tags {
  display: flex; flex-wrap: wrap; gap: 8px; margin-bottom: 1.25rem;
}
.tech-tag {
  font-family: var(--font-mono, monospace);
  font-size: 0.72rem; letter-spacing: 0.04em;
  padding: 5px 12px;
  border: 1px solid #2a2a2a; color: #bbb;
}
.tech-prose { margin-top: 0; }

/* Additional Info — live link */
.visit-btn {
  display: inline-flex; align-items: center; gap: 6px;
  margin-top: 1.25rem;
  font-family: var(--font-display, sans-serif);
  font-size: 0.85rem; font-weight: 600;
  color: #fff; text-decoration: none;
  transition: opacity 0.2s;
}
.visit-btn:hover { opacity: 0.7; }

@media (max-width: 600px) {
  .modal-backdrop { padding: 0; align-items: flex-end; }
  .modal-panel    { max-width: 100%; max-height: 90vh; }
}
</style>
