import { createRouter, createWebHistory } from 'vue-router'
import PortfolioView from '../views/PortfolioView.vue'

const routes = [
  {
    path: '/',
    component: PortfolioView,
  },
  {
    path: '/admin/login',
    component: () => import('../views/LoginView.vue'),
  },
  {
    path: '/admin',
    component: () => import('../views/AdminView.vue'),
    beforeEnter: () => {
      if (!localStorage.getItem('admin_token')) return '/admin/login'
    },
  },
]

export default createRouter({
  history: createWebHistory(),
  routes,
})
