<script setup>
import { computed, onMounted, ref } from 'vue'
import { useRouter } from 'vue-router'
import api from '../services/api'
import { useAuthStore } from '../stores/auth'

const router = useRouter()
const authStore = useAuthStore()

const diasSemana = [
  'Lunes',
  'Martes',
  'Miércoles',
  'Jueves',
  'Viernes',
  'Sábado',
  'Domingo'
]

const diasSegunFecha = [
  'Domingo',
  'Lunes',
  'Martes',
  'Miércoles',
  'Jueves',
  'Viernes',
  'Sábado'
]

const diaSeleccionado = ref(diasSegunFecha[new Date().getDay()])
const minutaActual = ref(null)

const cargando = ref(false)
const mensajeError = ref('')

const obtenerFechaActual = () => {
  const fecha = new Date()

  const anio = fecha.getFullYear()
  const mes = String(fecha.getMonth() + 1).padStart(2, '0')
  const dia = String(fecha.getDate()).padStart(2, '0')

  return `${anio}-${mes}-${dia}`
}

const normalizarTexto = texto =>
  texto
    ?.normalize('NFD')
    .replace(/[\u0300-\u036f]/g, '')
    .toLowerCase()

const detalleDiaSeleccionado = computed(() => {
  if (!minutaActual.value?.dias) {
    return null
  }

  return minutaActual.value.dias.find(
    dia =>
      normalizarTexto(dia.diaSemana) ===
      normalizarTexto(diaSeleccionado.value)
  )
})

const diaTieneInformacion = nombreDia => {
  return minutaActual.value?.dias?.some(
    dia =>
      normalizarTexto(dia.diaSemana) ===
      normalizarTexto(nombreDia)
  )
}

const cargarMinutaActual = async () => {
  if (!authStore.idUsuario) {
    router.push('/login')
    return
  }

  cargando.value = true
  mensajeError.value = ''

  try {
    const respuesta = await api.get(
      `/api/minutas/deportista/${authStore.idUsuario}`
    )

    const fechaActual = obtenerFechaActual()

    const minutasAsignadas = respuesta.data
      .filter(minuta => minuta.esPlantilla !== true)
      .sort((a, b) => b.idMinuta - a.idMinuta)

    minutaActual.value =
      minutasAsignadas.find(minuta => {
        const estadoActivo =
          minuta.estado?.toUpperCase() === 'ACTIVA'

        const fechaValida =
          minuta.fechaInicio <= fechaActual &&
          minuta.fechaFin >= fechaActual

        return estadoActivo && fechaValida
      }) || null
  } catch (error) {
    console.error(error)
    mensajeError.value = 'No se pudo cargar la minuta asignada.'
  } finally {
    cargando.value = false
  }
}

onMounted(() => {
  cargarMinutaActual()
})
</script>

<template>
  <div class="min-vh-100 bg-light">
    <nav class="navbar navbar-dark bg-success shadow-sm">
      <div class="container">
        <span class="navbar-brand fw-bold">
          <i class="bi bi-journal-medical me-2"></i>
          Mi minuta semanal
        </span>

        <button
          class="btn btn-outline-light"
          type="button"
          @click="router.push('/deportista')"
        >
          <i class="bi bi-arrow-left me-1"></i>
          Volver al inicio
        </button>
      </div>
    </nav>

    <main class="container py-4">
      <div
        v-if="cargando"
        class="text-center py-5"
      >
        <div class="spinner-border text-success"></div>
        <p class="text-muted mt-3">Cargando minuta...</p>
      </div>

      <div
        v-else-if="mensajeError"
        class="alert alert-danger"
      >
        {{ mensajeError }}
      </div>

      <div
        v-else-if="!minutaActual"
        class="card border-0 shadow-sm"
      >
        <div class="card-body text-center py-5">
          <i class="bi bi-calendar-x fs-1 text-muted"></i>

          <h4 class="mt-3">No tienes una minuta vigente</h4>

          <p class="text-muted mb-0">
            Tu nutricionista todavía no te ha asignado una minuta
            para la fecha actual.
          </p>
        </div>
      </div>

      <template v-else>
        <div class="card border-0 shadow-sm mb-4">
          <div class="card-body">
            <div
              class="d-flex flex-column flex-md-row
                     justify-content-between gap-3"
            >
              <div>
                <h3 class="fw-bold mb-1">
                  {{ minutaActual.nombre || 'Minuta asignada' }}
                </h3>

                <span class="badge bg-success">
                  {{ minutaActual.estado }}
                </span>
              </div>

              <div class="text-md-end text-muted">
                <div>
                  Inicio: {{ minutaActual.fechaInicio }}
                </div>

                <div>
                  Término: {{ minutaActual.fechaFin }}
                </div>
              </div>
            </div>
          </div>
        </div>

        <div class="card border-0 shadow-sm mb-4">
          <div class="card-header bg-white py-3">
            <h5 class="mb-0">
              Selecciona un día
            </h5>
          </div>

          <div class="card-body">
            <div class="row g-2">
              <div
                v-for="dia in diasSemana"
                :key="dia"
                class="col-6 col-md"
              >
                <button
                  class="btn w-100"
                  type="button"
                  :class="[
                    diaSeleccionado === dia
                      ? 'btn-success'
                      : 'btn-outline-success',
                    !diaTieneInformacion(dia)
                      ? 'opacity-50'
                      : ''
                  ]"
                  @click="diaSeleccionado = dia"
                >
                  {{ dia }}
                </button>
              </div>
            </div>
          </div>
        </div>

        <div
          v-if="!detalleDiaSeleccionado"
          class="card border-0 shadow-sm"
        >
          <div class="card-body text-center py-5">
            <i class="bi bi-info-circle fs-2 text-muted"></i>

            <p class="text-muted mt-3 mb-0">
              No hay comidas configuradas para
              {{ diaSeleccionado }}.
            </p>
          </div>
        </div>

        <div v-else>
          <div class="d-flex justify-content-between mb-3">
            <h3 class="fw-bold">
              {{ detalleDiaSeleccionado.diaSemana }}
            </h3>

            <span class="badge bg-warning text-dark fs-6">
              {{ detalleDiaSeleccionado.caloriasTotales }} kcal
            </span>
          </div>

          <div
            v-if="!detalleDiaSeleccionado.comidas?.length"
            class="alert alert-info"
          >
            Este día todavía no tiene comidas configuradas.
          </div>

          <div
            v-for="comida in detalleDiaSeleccionado.comidas"
            :key="comida.idComida"
            class="card border-0 shadow-sm mb-3"
          >
            <div class="card-header bg-white py-3">
              <div class="d-flex justify-content-between">
                <h5 class="mb-0">
                  <i class="bi bi-cup-hot me-2 text-success"></i>
                  {{ comida.nombre }}
                </h5>

                <span class="text-muted">
                  {{ comida.horario }}
                </span>
              </div>
            </div>

            <div class="card-body">
              <div
                v-if="!comida.alimentos?.length"
                class="text-muted"
              >
                Esta comida no tiene alimentos.
              </div>

              <div class="row g-3">
                <div
                  v-for="alimento in comida.alimentos"
                  :key="alimento.idAlimento"
                  class="col-12 col-md-6 col-lg-4"
                >
                  <div class="border rounded-3 p-3 h-100">
                    <h6 class="fw-bold">
                      {{ alimento.nombre }}
                    </h6>

                    <div class="small text-muted">
                      <div>
                        Calorías: {{ alimento.calorias }} kcal
                      </div>

                      <div>
                        Proteínas: {{ alimento.proteinas }} g
                      </div>

                      <div>
                        Carbohidratos:
                        {{ alimento.carbohidratos }} g
                      </div>

                      <div>
                        Grasas: {{ alimento.grasas }} g
                      </div>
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
