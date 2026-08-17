<script setup>
import { computed, onMounted, ref } from 'vue'
import { useRouter } from 'vue-router'
import api from '../services/api'
import { useAuthStore } from '../stores/auth'

const router = useRouter()
const authStore = useAuthStore()

const diasSemana = [
  { nombre: 'Lunes', valor: 'LUNES' },
  { nombre: 'Martes', valor: 'MARTES' },
  { nombre: 'Miércoles', valor: 'MIERCOLES' },
  { nombre: 'Jueves', valor: 'JUEVES' },
  { nombre: 'Viernes', valor: 'VIERNES' },
  { nombre: 'Sábado', valor: 'SABADO' },
  { nombre: 'Domingo', valor: 'DOMINGO' }
]

const plan = ref(null)
const diaSeleccionado = ref('LUNES')
const cargando = ref(false)
const mensajeError = ref('')

const rutinasDia = computed(() =>
  plan.value?.rutinas?.filter(
    rutina => rutina.dia?.toUpperCase() === diaSeleccionado.value
  ) ?? []
)

const diaTieneRutinas = dia =>
  plan.value?.rutinas?.some(
    rutina => rutina.dia?.toUpperCase() === dia
  ) ?? false

const nombreDiaSeleccionado = computed(() =>
  diasSemana.find(dia => dia.valor === diaSeleccionado.value)?.nombre
)

const tituloRutina = (rutina, indice) => {
  if (rutina.tipo?.toUpperCase() !== 'OCUPADO') {
    return rutina.tipo
  }

  const numero = rutinasDia.value
    .slice(0, indice + 1)
    .filter(item => item.tipo?.toUpperCase() === 'OCUPADO')
    .length

  return `OCUPADO ${numero}`
}

const duracionEjercicio = ejercicio => {
  const minutos = ejercicio.duracionMinutos ?? 0
  const segundos = ejercicio.duracionSegundos ?? 0

  if (!minutos && !segundos) return 'Sin duración indicada'
  if (minutos && segundos) return `${minutos} min ${segundos} s`
  if (minutos) return `${minutos} min`
  return `${segundos} s`
}

const cargarPlan = async () => {
  if (!authStore.idUsuario) {
    router.push('/login')
    return
  }

  cargando.value = true
  mensajeError.value = ''

  try {
    const respuesta = await api.get(
      `/api/planes-deportivos/deportista/${authStore.idUsuario}/vigente`
    )
    plan.value = respuesta.data

    const primerDiaConRutina = diasSemana.find(dia => diaTieneRutinas(dia.valor))
    if (primerDiaConRutina) {
      diaSeleccionado.value = primerDiaConRutina.valor
    }
  } catch (error) {
    if (error.response?.status === 404) {
      plan.value = null
    } else {
      console.error(error)
      mensajeError.value = 'No se pudo cargar tu plan de entrenamiento.'
    }
  } finally {
    cargando.value = false
  }
}

onMounted(cargarPlan)
</script>

<template>
  <div class="min-vh-100 bg-light">
    <nav class="navbar navbar-dark bg-primary shadow-sm">
      <div class="container">
        <span class="navbar-brand fw-bold">
          <i class="bi bi-clipboard2-pulse me-2"></i>
          Mi plan de entrenamiento
        </span>

        <button class="btn btn-outline-light" type="button" @click="router.push('/deportista')">
          <i class="bi bi-arrow-left me-1"></i>
          Volver al inicio
        </button>
      </div>
    </nav>

    <main class="container py-4">
      <div v-if="cargando" class="text-center py-5">
        <div class="spinner-border text-primary"></div>
        <p class="text-muted mt-3">Cargando plan...</p>
      </div>

      <div v-else-if="mensajeError" class="alert alert-danger">
        {{ mensajeError }}
      </div>

      <div v-else-if="!plan" class="card border-0 shadow-sm">
        <div class="card-body text-center py-5">
          <i class="bi bi-calendar-x fs-1 text-muted"></i>
          <h4 class="mt-3">No tienes un plan vigente</h4>
          <p class="text-muted mb-0">
            Tu entrenador todavía no te ha asignado un plan de entrenamiento.
          </p>
        </div>
      </div>

      <template v-else>
        <div class="card border-0 shadow-sm mb-4">
          <div class="card-body d-flex justify-content-between align-items-center">
            <div>
              <h3 class="fw-bold mb-1">Plan semanal</h3>
              <span class="badge bg-success">{{ plan.estado }}</span>
            </div>
            <span class="text-muted">Plan N.º {{ plan.idPlan }}</span>
          </div>
        </div>

        <div class="card border-0 shadow-sm mb-4">
          <div class="card-header bg-white py-3">
            <h5 class="mb-0">Selecciona un día</h5>
          </div>
          <div class="card-body">
            <div class="row g-2">
              <div v-for="dia in diasSemana" :key="dia.valor" class="col-6 col-md">
                <button
                  class="btn w-100"
                  type="button"
                  :disabled="!diaTieneRutinas(dia.valor)"
                  :class="diaSeleccionado === dia.valor ? 'btn-primary' : 'btn-outline-primary'"
                  @click="diaSeleccionado = dia.valor"
                >
                  {{ dia.nombre }}
                </button>
              </div>
            </div>
          </div>
        </div>

        <div class="d-flex justify-content-between align-items-center mb-3">
          <h3 class="fw-bold mb-0">{{ nombreDiaSeleccionado }}</h3>
          <span class="badge bg-primary fs-6">{{ rutinasDia.length }} variantes</span>
        </div>

        <div v-if="!rutinasDia.length" class="alert alert-info">
          Este día corresponde a descanso.
        </div>

        <div
          v-for="(rutina, indice) in rutinasDia"
          :key="rutina.idRutina"
          class="card border-0 shadow-sm mb-3"
        >
          <div class="card-header bg-white py-3">
            <h5 class="mb-0">
              <i class="bi bi-lightning-charge-fill text-primary me-2"></i>
              Rutina {{ tituloRutina(rutina, indice) }}
            </h5>
          </div>

          <div class="card-body">
            <div class="row g-3">
              <div
                v-for="ejercicio in rutina.ejercicios"
                :key="ejercicio.idEjercicio"
                class="col-12 col-md-6 col-lg-4"
              >
                <div class="border rounded-3 p-3 h-100">
                  <h6 class="fw-bold mb-2">{{ ejercicio.nombre }}</h6>
                  <p v-if="ejercicio.descripcion" class="small text-muted">
                    {{ ejercicio.descripcion }}
                  </p>
                  <div class="small">
                    <div><strong>Tipo:</strong> {{ ejercicio.tipo || 'No indicado' }}</div>
                    <div><strong>Duración:</strong> {{ duracionEjercicio(ejercicio) }}</div>
                    <div v-if="ejercicio.series"><strong>Series:</strong> {{ ejercicio.series }}</div>
                    <div v-if="ejercicio.repeticiones">
                      <strong>Repeticiones:</strong> {{ ejercicio.repeticiones }}
                    </div>
                    <div v-if="ejercicio.equipoNecesario">
                      <strong>Equipo:</strong> {{ ejercicio.equipoNecesario }}
                    </div>
                  </div>
                </div>
              </div>
            </div>
          </div>
        </div>
      </template>
    </main>
  </div>
</template>
