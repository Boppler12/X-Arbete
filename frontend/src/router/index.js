import { createRouter, createWebHistory } from 'vue-router'
import MainLayout from '../../Layouts/MainLayout.vue'
import HomeView from '../views/HomeView.vue'
import LoginView from '../views/LoginView.vue'
import DashboardView from '../views/Dashboard.vue'
import PrivacyView from '../views/PrivacyView.vue'

const router = createRouter({
  history: createWebHistory(),
  routes: [{
    path: '/',
    component: MainLayout,
    children: [
      { path: '', component: HomeView },
      { path: 'login', component: LoginView },
      {
        path: 'dashboard',
        component: DashboardView,
        meta: {
          requiresAuth: true
        }
      },
      { path: 'privacy', component: PrivacyView },
    ],
  }],
})

router.beforeEach((to, from, next) => {
  const user = localStorage.getItem("user")

  if (to.meta.requiresAuth && !user) {
    next("/login")
    return
  }

  next()
})

export default router