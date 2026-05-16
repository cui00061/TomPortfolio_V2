<template>
  <section class="section section-pad" id="skills">
    <div class="sec-label">Technical Skills</div>
    <div class="skills-grid stagger-children">
      <SkillCard v-for="card in skillCards" :key="card.id" v-bind="card" />
    </div>
  </section>
</template>

<script setup>
import SkillCard from '../components/SkillCard.vue'

const skillCards = [
  {
    id: 'ai',
    index: 0,
    featured: true,
    label: 'Core Competency',
    title: 'AI-Powered Development',
    desc: 'Proficient in integrating LLMs into real development workflows — from AI-assisted coding and prompt engineering to building AI-native features with embedding APIs and semantic search.',
    tags: ['ChatGPT', 'Claude Code', 'GitHub Copilot', 'Spring AI', 'DeepSeek API', 'OpenAI Embeddings', 'Prompt Engineering'],
    stats: [
      { num: 2,  label: 'Full-stack apps built<br>with AI-assisted workflows' },
      { num: 5, suffix: '+', label: 'AI/ML tools integrated<br>into production projects' },
    ],
  },
  {
    id: 'backend',
    index: 1,
    label: 'Backend',
    title: 'Server & Data',
    tags: ['Spring Boot', 'Python FastAPI', 'MySQL', 'MariaDB', 'AWS EC2', 'Node.js', 'Firebase'],
  },
  {
    id: 'frontend',
    index: 2,
    label: 'Frontend',
    title: 'UI & Interaction',
    tags: ['Vue.js 3', 'Tailwind CSS', 'Cloudflare', 'HTML / CSS', 'Responsive Design'],
  },
  {
    id: 'languages',
    index: 3,
    label: 'Languages',
    title: 'Programming',
    tags: ['Java', 'Python', 'Go', 'C / C++', 'C#'],
  },
  {
    id: 'ml',
    index: 4,
    label: 'ML & DevOps',
    title: 'Data Science & Tools',
    tags: ['PyTorch', 'Scikit-learn', 'TensorFlow', 'Git / GitHub', 'IntelliJ IDEA', 'VS Code', 'VMware'],
  },
]
</script>

<style scoped>
.skills-grid {
  display: grid; grid-template-columns: 1fr 1fr; gap: 24px;
}
@media (max-width: 900px) {
  .skills-grid { grid-template-columns: 1fr; }
}
</style>
