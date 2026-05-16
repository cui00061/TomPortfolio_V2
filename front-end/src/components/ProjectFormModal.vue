<template>
  <div class="modal-backdrop">
    <div class="modal">
      <div class="modal-header">
        <span>{{ isEdit ? '// edit project' : '// new project' }}</span>
        <button class="close-btn" @click="$emit('close')">✕</button>
      </div>

      <form class="modal-form" @submit.prevent="handleSubmit">
        <div class="form-row">
          <div class="form-field">
            <label>num</label>
            <input v-model="form.num" placeholder="01" required />
          </div>
          <div class="form-field">
            <label>display order</label>
            <input v-model.number="form.displayOrder" type="number" placeholder="1" />
          </div>
        </div>

        <div class="form-field">
          <label>title</label>
          <input v-model="form.title" required />
        </div>

        <div class="form-field">
          <label>description</label>
          <textarea v-model="form.description" rows="3"></textarea>
        </div>

        <div class="form-field">
          <label>tags <span class="hint">(comma-separated)</span></label>
          <input v-model="form.tags" placeholder="Vue 3,Spring Boot,MySQL" />
        </div>

        <div class="form-row">
          <div class="form-field">
            <label>link</label>
            <input v-model="form.link" placeholder="https://..." />
          </div>
          <div class="form-field">
            <label>link text</label>
            <input v-model="form.linkText" placeholder="View Project" />
          </div>
        </div>

        <div class="form-field form-check">
          <input id="external" v-model="form.external" type="checkbox" />
          <label for="external">open in new tab</label>
        </div>

        <!-- Multi-image upload -->
        <div class="form-field">
          <label>screenshots <span class="hint">(multiple allowed)</span></label>
          <div class="img-grid">
            <!-- Existing / pending thumbnails -->
            <div
              v-for="(item, i) in allImages"
              :key="item.preview"
              class="img-thumb"
            >
              <img :src="item.preview" :alt="`screenshot ${i + 1}`" />
              <button type="button" class="thumb-remove" @click="removeImage(i)">✕</button>
            </div>
            <!-- Add more button -->
            <div class="img-add" @click="triggerFilePick">
              <span>+</span>
            </div>
          </div>
          <input
            ref="fileInput"
            type="file"
            accept="image/*"
            multiple
            style="display:none"
            @change="onFilesChange"
          />
        </div>

        <!-- Detail modal content -->
        <div class="form-section-label">// detail modal content</div>

        <div class="form-field">
          <label>overview <span class="hint">(replaces description in modal)</span></label>
          <textarea v-model="form.overview" rows="3" placeholder="Detailed project overview…"></textarea>
        </div>

        <div class="form-field">
          <label>what i built</label>
          <textarea v-model="form.whatBuilt" rows="3" placeholder="Technical implementation details…"></textarea>
        </div>

        <div class="form-field">
          <label>tech details <span class="hint">(prose for Tech Used tab)</span></label>
          <textarea v-model="form.techDetails" rows="2" placeholder="Additional context about the tech stack…"></textarea>
        </div>

        <div class="form-field">
          <label>what i learned</label>
          <textarea v-model="form.whatLearned" rows="3" placeholder="Key takeaways…"></textarea>
        </div>

        <div class="form-field">
          <label>additional info <span class="hint">(links, notes, extra context)</span></label>
          <textarea v-model="form.additionalInfo" rows="3" placeholder="GitHub link, live demo, or any extra notes…"></textarea>
        </div>

        <div v-if="error" class="form-error">{{ error }}</div>

        <div class="modal-actions">
          <button type="button" class="btn-cancel" @click="$emit('close')">cancel</button>
          <button type="submit" :disabled="loading">
            {{ loading ? 'saving…' : 'save →' }}
          </button>
        </div>
      </form>
    </div>
  </div>
</template>

<script setup>
import { ref, computed } from 'vue'
import axios from 'axios'

const props = defineProps({
  project: { type: Object, default: null },
})
const emit = defineEmits(['close', 'saved'])

const isEdit   = computed(() => !!props.project)
const loading  = ref(false)
const error    = ref('')
const fileInput = ref(null)

// Each entry: { preview: string, file: File|null, url: string|null }
// file = new upload, url = existing saved URL
const allImages = ref(
  (props.project?.imageUrls ?? []).map(url => ({ preview: url, file: null, url }))
)

const form = ref({
  num:            props.project?.num            ?? '',
  title:          props.project?.title          ?? '',
  description:    props.project?.desc           ?? '',
  tags:           Array.isArray(props.project?.tags)
                    ? props.project.tags.join(', ')
                    : (props.project?.tags ?? ''),
  link:           props.project?.link           ?? '',
  linkText:       props.project?.linkText       ?? '',
  external:       props.project?.external       ?? false,
  imageUrls:      '',
  displayOrder:   props.project?.displayOrder   ?? 0,
  overview:       props.project?.overview       ?? '',
  whatBuilt:      props.project?.whatBuilt      ?? '',
  whatLearned:    props.project?.whatLearned     ?? '',
  techDetails:    props.project?.techDetails    ?? '',
  additionalInfo: props.project?.additionalInfo ?? '',
})

function authHeader() {
  return { Authorization: `Bearer ${localStorage.getItem('admin_token')}` }
}

function triggerFilePick() {
  fileInput.value?.click()
}

function onFilesChange(e) {
  const files = Array.from(e.target.files ?? [])
  files.forEach(file => {
    allImages.value.push({ preview: URL.createObjectURL(file), file, url: null })
  })
  e.target.value = ''
}

function removeImage(index) {
  allImages.value.splice(index, 1)
}

async function uploadPending() {
  for (const item of allImages.value) {
    if (!item.file) continue
    const fd = new FormData()
    fd.append('file', item.file)
    const { data } = await axios.post('/api/admin/upload', fd, { headers: authHeader() })
    item.url = data.url
    item.file = null
  }
}

async function handleSubmit() {
  loading.value = true
  error.value   = ''
  try {
    await uploadPending()
    form.value.imageUrls = allImages.value.map(i => i.url).filter(Boolean).join(',')

    if (isEdit.value) {
      await axios.put(`/api/admin/projects/${props.project.id}`, form.value, { headers: authHeader() })
    } else {
      await axios.post('/api/admin/projects', form.value, { headers: authHeader() })
    }
    emit('saved')
  } catch {
    error.value = 'Failed to save. Please try again.'
  } finally {
    loading.value = false
  }
}
</script>

<style scoped>
.modal-backdrop {
  position: fixed;
  inset: 0;
  background: rgba(0, 0, 0, 0.75);
  display: flex;
  align-items: center;
  justify-content: center;
  z-index: 1000;
  padding: 1rem;
}

.modal {
  background: #111;
  border: 1px solid #2a2a2a;
  width: 100%;
  max-width: 560px;
  max-height: 90vh;
  overflow-y: auto;
}

.modal-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  padding: 1rem 1.25rem;
  border-bottom: 1px solid #2a2a2a;
  font-family: var(--font-mono);
  font-size: 0.85rem;
  color: var(--text-muted, #666);
}

.close-btn {
  background: none;
  border: none;
  color: var(--text-muted, #666);
  cursor: pointer;
  font-size: 0.9rem;
  padding: 0.1rem 0.3rem;
}

.modal-form {
  padding: 1.25rem;
  display: flex;
  flex-direction: column;
  gap: 1rem;
}

.form-row {
  display: grid;
  grid-template-columns: 1fr 1fr;
  gap: 1rem;
}

.form-field {
  display: flex;
  flex-direction: column;
  gap: 0.35rem;
}

.form-field label {
  font-family: var(--font-mono);
  font-size: 0.72rem;
  color: var(--text-muted, #666);
  text-transform: lowercase;
  letter-spacing: 0.05em;
}

.hint { opacity: 0.5; }

.form-field input,
.form-field textarea {
  background: #0a0a0a;
  border: 1px solid #2a2a2a;
  color: #fff;
  font-family: var(--font-mono);
  font-size: 0.85rem;
  padding: 0.55rem 0.7rem;
  outline: none;
  resize: vertical;
  transition: border-color 0.2s;
}

.form-field input:focus,
.form-field textarea:focus { border-color: #555; }

.form-check {
  flex-direction: row;
  align-items: center;
  gap: 0.6rem;
}

.form-check input[type="checkbox"] {
  width: 14px; height: 14px; padding: 0;
  accent-color: var(--text);
}

/* Multi-image grid */
.img-grid {
  display: grid;
  grid-template-columns: repeat(auto-fill, minmax(100px, 1fr));
  gap: 0.5rem;
}

.img-thumb {
  position: relative;
  aspect-ratio: 4/3;
  overflow: hidden;
  background: #0a0a0a;
  border: 1px solid #2a2a2a;
}

.img-thumb img {
  width: 100%; height: 100%; object-fit: contain; display: block;
}

.thumb-remove {
  position: absolute;
  top: 3px; right: 3px;
  background: rgba(0,0,0,0.7);
  border: none;
  color: #ccc;
  font-size: 0.65rem;
  width: 18px; height: 18px;
  border-radius: 50%;
  cursor: pointer;
  display: flex; align-items: center; justify-content: center;
  line-height: 1;
}

.thumb-remove:hover { background: #e05555; color: #fff; }

.img-add {
  aspect-ratio: 4/3;
  border: 1px dashed #2a2a2a;
  display: flex; align-items: center; justify-content: center;
  cursor: pointer;
  transition: border-color 0.2s;
  color: var(--text-muted, #666);
  font-size: 1.4rem;
  font-weight: 300;
}

.img-add:hover { border-color: #555; color: var(--text); }

.form-section-label {
  font-family: var(--font-mono);
  font-size: 0.72rem;
  color: #444;
  letter-spacing: 0.05em;
  padding-top: 0.5rem;
  border-top: 1px solid #1a1a1a;
}

.form-error {
  font-family: var(--font-mono);
  font-size: 0.8rem;
  color: #e05555;
}

.modal-actions {
  display: flex;
  justify-content: flex-end;
  gap: 0.75rem;
  margin-top: 0.25rem;
}

.btn-cancel {
  background: none;
  border: 1px solid #2a2a2a;
  color: var(--text-muted, #666);
  font-family: var(--font-mono);
  font-size: 0.82rem;
  padding: 0.55rem 1rem;
  cursor: pointer;
}

button[type="submit"] {
  background: var(--text);
  color: var(--bg);
  border: none;
  font-family: var(--font-mono);
  font-size: 0.82rem;
  padding: 0.55rem 1.1rem;
  cursor: pointer;
  transition: opacity 0.2s;
}

button[type="submit"]:disabled {
  opacity: 0.5;
  cursor: not-allowed;
}
</style>
