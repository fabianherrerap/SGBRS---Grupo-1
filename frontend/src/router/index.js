import { createRouter, createWebHistory } from 'vue-router'
import HomeView from '../views/HomeView.vue'
import PreferenciaAlimentariaView from '../views/PreferenciaAlimentariaView.vue'

const router = createRouter({
  history: createWebHistory(import.meta.env.BASE_URL),
  routes: [
    {
      path: '/',
      name: 'home',
      component: HomeView
    }
    ,
    {
      path: '/preferencia-alimentaria',
      name: 'preferencia-alimentaria',
      component: PreferenciaAlimentariaView
    }

  ]
})

export default router
