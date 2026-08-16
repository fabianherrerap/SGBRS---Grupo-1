import { createRouter, createWebHistory } from 'vue-router'
import HomeView from '../views/HomeView.vue'
import CrearPlanView from '../views/CrearPlanView.vue'
import LoginView from '../views/LoginView.vue'
import RegistroView from '../views/RegistroView.vue'
import NutricionistaView from '../views/NutricionistaView.vue'

const router = createRouter({
  history: createWebHistory(import.meta.env.BASE_URL),
  routes: [
    {
      path: '/',
      name: 'home',
      component: HomeView
    },
    {
      path: '/crear-plan/:id',
      name: 'crear-plan',
      component: CrearPlanView
      path: '/login',
      name: 'login',
      component: LoginView
    },
    {
      path: '/signup',
      name: 'signup',
      component: RegistroView
    },
    {
      path: '/nutricionista',
      name: 'nutricionista',
      component: NutricionistaView
    }
  ]
})

export default router