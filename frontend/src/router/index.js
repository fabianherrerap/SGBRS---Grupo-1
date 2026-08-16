import { createRouter, createWebHistory } from 'vue-router'
import HomeView from '../views/HomeView.vue'
import CrearPlanView from '../views/CrearPlanView.vue'
import LoginView from '../views/LoginView.vue'
import RegistroView from '../views/RegistroView.vue'
import PreferenciaAlimentariaView from '../views/PreferenciaAlimentariaView.vue'
import NutricionistaView from '../views/NutricionistaView.vue'
import FormularioDeportistaView from '@/views/FormularioDeportistaView.vue'
import DeportistaHomeView from '@/views/DeportistaHomeView.vue'

const router = createRouter({
  history: createWebHistory(import.meta.env.BASE_URL),
  routes: [
    {
      path: '/',
      name: 'home',
      component: HomeView
    },

    // Ruta de creación de plan deportivo.
    // Se mantiene separada de /login porque durante el merge ambas rutas
    // quedaron accidentalmente dentro del mismo objeto y /login sobrescribía
    // las propiedades path, name y component de /crear-plan/:id.
    {
      path: '/crear-plan/:id',
      name: 'crear-plan',
      component: CrearPlanView
    },

    {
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
    },
    {
      path: '/datos-fisicos',
      name: 'datos-fisicos',
      component: FormularioDeportistaView
    },
    {
      path: '/deportista',
      name: 'deportista',
      component: DeportistaHomeView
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
