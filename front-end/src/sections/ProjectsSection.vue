<template>
  <section class="section section-pad" id="projects">
    <div class="sec-label">Projects</div>

    <div v-if="loading" class="projects-loading">Loading projects…</div>
    <div v-else-if="error" class="projects-error">Failed to load projects.</div>
    <template v-else>
      <ProjectCase
        v-for="(project, i) in projects"
        :key="project.id"
        v-bind="project"
        :reverse="i % 2 === 1"
        @openDetail="openModal(project)"
      />
    </template>

    <ProjectDetailModal
      :show="showModal"
      :project="selectedProject"
      @close="closeModal"
    />
  </section>
</template>

<script setup>
import { ref, onMounted, nextTick } from 'vue'
import axios from 'axios'
import ProjectCase from '../components/ProjectCase.vue'
import ProjectDetailModal from '../components/ProjectDetailModal.vue'
import { useScrollReveal } from '../composables/useScrollReveal.js'

const { reobserve } = useScrollReveal()

const projects = ref([])
const loading = ref(true)
const error = ref(false)

const showModal      = ref(false)
const selectedProject = ref({})

function openModal(project) {
  selectedProject.value = project
  showModal.value = true
}

function closeModal() {
  showModal.value = false
}

onMounted(async () => {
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
    await nextTick()
    reobserve()
  }
})
</script>
