import { createRouter, createWebHistory } from 'vue-router'
//import { useAuthStore } from '../stores/auth'
import HomeView from '../views/HomeView.vue'
import CrearPlanView from '../views/CrearPlanView.vue'
import LoginView from '../views/LoginView.vue'
import RegistroView from '../views/RegistroView.vue'
import PreferenciaAlimentariaView from '../views/PreferenciaAlimentariaView.vue'
import NutricionistaView from '../views/NutricionistaView.vue'
import MinutaDeportistaView from '../views/MinutaDeportistaView.vue'
import FormularioDeportistaView from '@/views/FormularioDeportistaView.vue'
import DeportistaHomeView from '@/views/DeportistaHomeView.vue'
import AdminView from '../views/AdminView.vue'
import EntrenadorView from '@/views/EntrenadorView.vue'
import PlanDeportistaView from '@/views/PlanDeportistaView.vue'
import PerfilView from '@/views/PerfilView.vue'
import MetaPersonalView from '@/views/MetaPersonalView.vue'
import DatosPersonalesView from '@/views/DatosPersonalesView.vue'
import LimitacionesView from '@/views/LimitacionesView.vue'

// CORRECCIÓN DE INTEGRACIÓN:
// LoginView y RegistroView habían quedado importados dos veces después de actualizar
// la rama con main. Se eliminaron los imports duplicados porque provocaban
// redeclaración de identificadores y podían impedir que Vue renderizara la aplicación.

const router = createRouter({
  history: createWebHistory(import.meta.env.BASE_URL),
  routes: [
    {
      path: '/',
      name: 'home',
      component: HomeView
    },

    // CORRECCIÓN DE INTEGRACIÓN:
    // /crear-plan/:id debe mantenerse como una ruta independiente.
    // En una resolución anterior de conflictos había quedado dentro del mismo
    // objeto que /login, haciendo que las propiedades de /login sobrescribieran
    // path, name y component de la ruta de creación de plan.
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
      path: '/entrenador',
      name: 'entrenador',
      component: EntrenadorView
    },
    {
      path: '/deportista/minuta',
      name: 'minuta-deportista',
      component: MinutaDeportistaView
    },
    {
      path: '/deportista/plan',
      name: 'plan-deportista',
      component: PlanDeportistaView
    },
    {
      path: '/deportista/registro-corporal',
      name: 'datos-fisicos',
      component: FormularioDeportistaView
    },
    {
      path: '/deportista/datos-personales',
      name: 'deportista-datos-personales',
      component: DatosPersonalesView
    },
    {
      path: '/deportista/limitaciones',
      name: 'deportista-limitaciones',
      component: LimitacionesView
    },
    {
      path: '/deportista',
      name: 'deportista',
      component: DeportistaHomeView
    }
    ,
    {
      path: '/deportista/preferencia-alimentaria',
      name: 'preferencia-alimentaria',
      component: PreferenciaAlimentariaView
    },

    {
      path: '/admin',
      name: 'admin',
      component: AdminView,
      meta: {
        requiresAuth: true,
        requiresAdmin: true
      }
    }
    ,
    {
      path: '/deportista/perfil',
      name: 'deportista-perfil',
      component: PerfilView
    }
    ,
    {
      path: '/deportista/meta-personal',
      name: 'deportista-meta-personal',
      component: MetaPersonalView
    }

  ]
})

/*
router.beforeEach((to) => {
  const authStore = useAuthStore()

  if (to.meta.requiresAuth && !authStore.isAuthenticated) {
    return '/login'
  }

  if (
    to.meta.requiresAdmin &&
    String(authStore.rol).toUpperCase() !== 'ADMIN'
  ) {
    return '/'
  }
})
*/

export default router
