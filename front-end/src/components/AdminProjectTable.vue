<template>
  <div class="table-wrap">
    <div class="table-header">
      <span class="table-title">projects</span>
      <button class="btn-add" @click="openCreate">+ new project</button>
    </div>

    <div v-if="loading" class="table-state">Loading…</div>
    <div v-else-if="error"  class="table-state table-error">Failed to load projects.</div>
    <template v-else>
      <table class="proj-table">
        <thead>
          <tr>
            <th>#</th>
            <th>title</th>
            <th>tags</th>
            <th>order</th>
            <th></th>
          </tr>
        </thead>
        <tbody>
          <tr v-for="p in projects" :key="p.id">
            <td class="mono">{{ p.num }}</td>
            <td>{{ p.title }}</td>
            <td class="mono tags-cell">{{ Array.isArray(p.tags) ? p.tags.join(', ') : p.tags }}</td>
            <td class="mono">{{ p.displayOrder }}</td>
            <td class="actions-cell">
              <button class="btn-edit"   @click="openEdit(p)">edit</button>
              <button class="btn-delete" @click="handleDelete(p)">delete</button>
            </td>
          </tr>
        </tbody>
      </table>
      <div v-if="projects.length === 0" class="table-state">No projects yet.</div>
    </template>
  </div>

  <ProjectFormModal
    v-if="modalOpen"
    :project="editingProject"
    @close="modalOpen = false"
    @saved="onSaved"
  />
</template>

<script setup>
import { ref, onMounted } from 'vue'
import axios from 'axios'
import ProjectFormModal from './ProjectFormModal.vue'

const projects       = ref([])
const loading        = ref(true)
const error          = ref(false)
const modalOpen      = ref(false)
const editingProject = ref(null)

function authHeader() {
  return { Authorization: `Bearer ${localStorage.getItem('admin_token')}` }
}

async function fetchProjects() {
  loading.value = true
  error.value   = false
  try {
    const { data } = await axios.get('/api/projects')
    projects.value = data.map(p => ({
      id:             p.id,
      num:            p.num,
      title:          p.title,
      desc:           p.description,
      tags:           p.tags,
      link:           p.link,
      linkText:       p.linkText,
      external:       p.external,
      imageUrls:      p.imageUrls,
      displayOrder:   p.displayOrder,
      overview:       p.overview,
      whatBuilt:      p.whatBuilt,
      whatLearned:    p.whatLearned,
      techDetails:    p.techDetails,
      additionalInfo: p.additionalInfo,
    }))
  } catch {
    error.value = true
  } finally {
    loading.value = false
  }
}

function openCreate() {
  editingProject.value = null
  modalOpen.value      = true
}

function openEdit(project) {
  editingProject.value = project
  modalOpen.value      = true
}

async function handleDelete(project) {
  if (!confirm(`Delete "${project.title}"?`)) return
  try {
    await axios.delete(`/api/admin/projects/${project.id}`, { headers: authHeader() })
    await fetchProjects()
  } catch {
    alert('Failed to delete project.')
  }
}

function onSaved() {
  modalOpen.value = false
  fetchProjects()
}

onMounted(fetchProjects)
</script>

<style scoped>
.table-wrap {
  display: flex;
  flex-direction: column;
  gap: 1.25rem;
}

.table-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
}

.table-title {
  font-family: var(--font-mono);
  font-size: 0.85rem;
  color: var(--text-muted, #666);
}

.btn-add {
  background: var(--text);
  color: var(--bg);
  border: none;
  font-family: var(--font-mono);
  font-size: 0.8rem;
  padding: 0.5rem 1rem;
  cursor: pointer;
  transition: opacity 0.2s;
}

.btn-add:hover { opacity: 0.85; }

.proj-table {
  width: 100%;
  border-collapse: collapse;
  font-size: 0.88rem;
}

.proj-table th {
  font-family: var(--font-mono);
  font-size: 0.72rem;
  color: var(--text-muted, #666);
  text-align: left;
  padding: 0.5rem 0.75rem;
  border-bottom: 1px solid #2a2a2a;
  text-transform: lowercase;
  letter-spacing: 0.04em;
}

.proj-table td {
  padding: 0.75rem;
  border-bottom: 1px solid #1a1a1a;
  vertical-align: middle;
}

.mono { font-family: var(--font-mono); font-size: 0.82rem; }

.tags-cell {
  color: var(--text-muted, #666);
  font-size: 0.78rem;
}

.actions-cell {
  display: flex;
  gap: 0.5rem;
  justify-content: flex-end;
}

.btn-edit,
.btn-delete {
  background: none;
  border: 1px solid #2a2a2a;
  font-family: var(--font-mono);
  font-size: 0.75rem;
  padding: 0.3rem 0.65rem;
  cursor: pointer;
  transition: border-color 0.2s, color 0.2s;
}

.btn-edit  { color: var(--text-muted, #666); }
.btn-edit:hover  { border-color: #555; color: var(--text); }

.btn-delete { color: #8a3a3a; border-color: #3a1a1a; }
.btn-delete:hover { border-color: #e05555; color: #e05555; }

.table-state {
  font-family: var(--font-mono);
  font-size: 0.85rem;
  color: var(--text-muted, #666);
  padding: 2rem 0;
  text-align: center;
}

.table-error { color: #e05555; }
</style>
