import { createRouter, createWebHistory } from 'vue-router'
import MainLayout from '../../Layouts/MainLayout.vue'
import HomeView from '../views/HomeView.vue'
import LoginView from '../views/LoginView.vue'
import DashboardView from '../views/Dashboard.vue'
import PrivacyView from '../views/PrivacyView.vue'
import AnnonsView from '../views/AnnonsView.vue'


const router = createRouter({
  history: createWebHistory(),
  routes: [{
    path: '/',
    component: MainLayout,
    children: [
      { path: '', component: HomeView },
      { path: 'login', component: LoginView },
      { path: 'dashboard', component: DashboardView },
      { path: 'privacy', component: PrivacyView },
      { path: 'annons', component: AnnonsView },
    ],
  }],
})

export default router