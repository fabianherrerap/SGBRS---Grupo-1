<script setup>
import { onMounted, ref } from 'vue'
import { useRouter } from 'vue-router'
import { useAuthStore } from '../stores/auth'
import api from '../services/api'

const router = useRouter()
const authStore = useAuthStore()
const deportistas = ref([])
const cargando = ref(true)
const mensajeError = ref('')
const mensajeExito = ref('')
const idDeportistaAntiguo = ref('')

const cargarDeportistas = async () => {
  cargando.value = true
  mensajeError.value = ''

  try {
    const respuesta = await api.get(
      `/api/entrenadores/${authStore.idUsuario}/deportistas`
    )
    deportistas.value = respuesta.data
  } catch (error) {
    mensajeError.value =
      error.response?.data?.message ||
      'No se pudieron cargar los deportistas asignados.'
  } finally {
    cargando.value = false
  }
}

const asignarDeportistaAntiguo = async () => {
  const idDeportista = Number(idDeportistaAntiguo.value)

  mensajeError.value = ''
  mensajeExito.value = ''

  if (!Number.isInteger(idDeportista) || idDeportista <= 0) {
    mensajeError.value = 'Ingresa un ID de deportista válido.'
    return
  }

  try {
    const respuesta = await api.post(
      `/api/entrenadores/asignar-automaticamente/${idDeportista}`
    )

    idDeportistaAntiguo.value = ''

    if (respuesta.data.idEntrenador === authStore.idUsuario) {
      mensajeExito.value = 'Deportista asignado a tu lista correctamente.'
      await cargarDeportistas()
    } else {
      mensajeExito.value =
        `El sistema asignó al deportista al entrenador #${respuesta.data.idEntrenador}.`
    }
  } catch (error) {
    mensajeError.value =
      error.response?.data?.message ||
      'No se pudo asignar el deportista.'
  }
}

const crearPlan = (idDeportista) => {
  router.push(`/crear-plan/${idDeportista}`)
}

const cerrarSesion = () => {
  authStore.logout()
  router.push('/login')
}

onMounted(cargarDeportistas)
</script>

<template>
  <div class="min-vh-100 bg-light">
    <nav class="navbar navbar-dark bg-primary shadow-sm">
      <div class="container">
        <span class="navbar-brand fw-bold mb-0">
          <i class="bi bi-clipboard2-pulse me-2"></i>
          Panel del entrenador
        </span>

        <button class="btn btn-outline-light" type="button" @click="cerrarSesion">
          <i class="bi bi-box-arrow-right me-1"></i>
          Cerrar sesión
        </button>
      </div>
    </nav>

    <main class="container py-4">
      <div
        v-if="mensajeExito"
        class="alert alert-success alert-dismissible"
      >
        {{ mensajeExito }}
        <button
          class="btn-close"
          type="button"
          @click="mensajeExito = ''"
        ></button>
      </div>

      <div
        v-if="mensajeError"
        class="alert alert-danger alert-dismissible"
      >
        {{ mensajeError }}
        <button
          class="btn-close"
          type="button"
          @click="mensajeError = ''"
        ></button>
      </div>

      <section class="card border-0 shadow-sm mb-4">
        <div class="card-header bg-white py-3">
          <h5 class="mb-0">
            <i class="bi bi-people-fill text-primary me-2"></i>
            Deportistas asignados
          </h5>
        </div>

        <div v-if="cargando" class="card-body py-5 text-center text-muted">
          <span class="spinner-border spinner-border-sm me-2"></span>
          Cargando deportistas...
        </div>

        <div
          v-else-if="deportistas.length === 0"
          class="card-body py-5 text-center text-muted"
        >
          No tienes deportistas asignados todavía.
        </div>

        <div v-else class="list-group list-group-flush">
          <article
            v-for="deportista in deportistas"
            :key="deportista.idUsuario"
            class="list-group-item p-3"
          >
            <div class="d-flex flex-column flex-md-row align-items-md-center gap-3">
              <div class="flex-grow-1">
                <h6 class="mb-1">
                  {{ deportista.nombreUsuario }}
                  {{ deportista.apellidoUsuario }}
                </h6>
                <div class="small text-muted">
                  Nivel: {{ deportista.nivelFisico || 'Sin registrar' }}
                  · Edad: {{ deportista.edad }}
                  · Peso: {{ deportista.pesoKg }} kg
                </div>
              </div>

              <button
                class="btn btn-primary"
                type="button"
                @click="crearPlan(deportista.idUsuario)"
              >
                <i class="bi bi-plus-circle me-1"></i>
                Crear plan deportivo
              </button>
            </div>
          </article>
        </div>
      </section>

      <section class="card border-0 shadow-sm">
        <div class="card-header bg-white py-3">
          <h5 class="mb-0">
            <i class="bi bi-person-add text-primary me-2"></i>
            Asignar cuenta antigua
          </h5>
        </div>

        <form class="card-body" @submit.prevent="asignarDeportistaAntiguo">
          <p class="text-muted small">
            Uso temporal para deportistas creados antes de la asignación
            automática. El sistema elegirá al entrenador con menor carga.
          </p>

          <div class="input-group">
            <input
              v-model="idDeportistaAntiguo"
              class="form-control"
              type="number"
              min="1"
              placeholder="ID del deportista"
            />
            <button class="btn btn-outline-primary" type="submit">
              Asignar automáticamente
            </button>
          </div>
        </form>
      </section>
    </main>
  </div>
</template>
