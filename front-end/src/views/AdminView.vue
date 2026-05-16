<template>
  <div class="admin-page">
    <header class="admin-header">
      <span class="admin-logo">// admin panel</span>
      <button class="logout-btn" @click="handleLogout">logout →</button>
    </header>

    <main class="admin-main">
      <AdminProjectTable />
    </main>
  </div>
</template>

<script setup>
import { useRouter } from 'vue-router'
import AdminProjectTable from '../components/AdminProjectTable.vue'

const router = useRouter()

function handleLogout() {
  localStorage.removeItem('admin_token')
  router.push('/admin/login')
}
</script>

<style scoped>
.admin-page {
  min-height: 100vh;
  background: var(--bg);
  color: var(--text);
}

.admin-header {
  display: flex;
  align-items: center;
  justify-content: space-between;
  padding: 1.25rem 2rem;
  border-bottom: 1px solid #2a2a2a;
}

.admin-logo {
  font-family: var(--font-mono);
  font-size: 0.9rem;
  color: var(--text-muted, #666);
}

.logout-btn {
  background: none;
  border: 1px solid #2a2a2a;
  color: var(--text-muted, #666);
  font-family: var(--font-mono);
  font-size: 0.8rem;
  padding: 0.4rem 0.9rem;
  cursor: pointer;
  transition: border-color 0.2s, color 0.2s;
}

.logout-btn:hover {
  border-color: #555;
  color: var(--text);
}

.admin-main {
  padding: 2rem;
  max-width: 1100px;
  margin: 0 auto;
}
</style>
