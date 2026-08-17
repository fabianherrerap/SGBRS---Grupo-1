<script setup>
import { computed, onMounted, ref, watch } from 'vue'
import { useRouter } from 'vue-router'
import api from '../services/api'
import { useAuthStore } from '../stores/auth'
import CrearPlantillaForm from '../components/CrearPlantillaForm.vue'

const router = useRouter()
const authStore = useAuthStore()

// Temporal: después obtendremos este ID desde el usuario autenticado.
const idNutricionista = authStore.idUsuario

const deportistas = ref([])
const plantillas = ref([])
const busqueda = ref('')

const idDeportistaSeleccionado = ref('')
const fichaNutricional = ref(null)
const cargandoFicha = ref(false)
const idPlantillaSeleccionada = ref('')
const idPlantillaDetalle = ref(null)
const fechaInicio = ref('')
const fechaFin = ref('')

const cargandoDeportistas = ref(false)
const cargandoPlantillas = ref(false)
const asignando = ref(false)
const eliminandoPlantilla = ref(null)

const mensajeExito = ref('')
const mensajeError = ref('')

const plantillaSeleccionada = computed(() =>
  plantillas.value.find(
    plantilla =>
      plantilla.idMinuta === Number(idPlantillaSeleccionada.value)
  )
)

const cargarDeportistas = async () => {
  cargandoDeportistas.value = true
  mensajeError.value = ''

  try {
    const respuesta = await api.get(
      `/api/nutricionistas/${idNutricionista}/deportistas`
    )

    deportistas.value = respuesta.data
  } catch (error) {
    console.error(error)
    mensajeError.value = 'No se pudieron cargar los deportistas.'
  } finally {
    cargandoDeportistas.value = false
  }
}


const cargarFichaNutricional = async idDeportista => {
  fichaNutricional.value = null

  if (!idDeportista) return

  cargandoFicha.value = true
  mensajeError.value = ''

  try {
    const respuesta = await api.get(
      `/api/nutricionistas/${idNutricionista}/deportistas/${idDeportista}/ficha`
    )

    fichaNutricional.value = respuesta.data
  } catch (error) {
    console.error(error)
    mensajeError.value =
      'No se pudo cargar la información del deportista.'
  } finally {
    cargandoFicha.value = false
  }
}


const buscarPlantillas = async () => {
  cargandoPlantillas.value = true
  mensajeError.value = ''

  try {
    const respuesta = await api.get(
      `/api/minutas/plantillas/nutricionista/${idNutricionista}`,
      {
        params: {
          nombre: busqueda.value
        }
      }
    )

    plantillas.value = respuesta.data
  } catch (error) {
    console.error(error)
    mensajeError.value = 'No se pudieron cargar las plantillas.'
  } finally {
    cargandoPlantillas.value = false
  }
}

const alternarDetallePlantilla = idPlantilla => {
  idPlantillaDetalle.value =
    idPlantillaDetalle.value === idPlantilla
      ? null
      : idPlantilla
}

const eliminarPlantilla = async plantilla => {
  const confirmada = window.confirm(
    `¿Eliminar la plantilla "${plantilla.nombre}"? Esta acción no elimina las minutas que ya fueron asignadas.`
  )

  if (!confirmada) return

  mensajeExito.value = ''
  mensajeError.value = ''
  eliminandoPlantilla.value = plantilla.idMinuta

  try {
    await api.delete(`/api/minutas/${plantilla.idMinuta}`)

    plantillas.value = plantillas.value.filter(
      item => item.idMinuta !== plantilla.idMinuta
    )

    if (
      Number(idPlantillaSeleccionada.value) ===
      plantilla.idMinuta
    ) {
      idPlantillaSeleccionada.value = ''
    }

    if (idPlantillaDetalle.value === plantilla.idMinuta) {
      idPlantillaDetalle.value = null
    }

    mensajeExito.value = 'Plantilla eliminada correctamente.'
  } catch (error) {
    console.error(error)
    mensajeError.value = 'No se pudo eliminar la plantilla.'
  } finally {
    eliminandoPlantilla.value = null
  }
}

const asignarPlantilla = async () => {
  mensajeExito.value = ''
  mensajeError.value = ''

  if (
    !idDeportistaSeleccionado.value ||
    !idPlantillaSeleccionada.value ||
    !fechaInicio.value ||
    !fechaFin.value
  ) {
    mensajeError.value = 'Debes completar todos los datos.'
    return
  }

  if (fechaFin.value < fechaInicio.value) {
    mensajeError.value =
      'La fecha de término no puede ser anterior a la fecha de inicio.'
    return
  }

  asignando.value = true

  try {
    await api.post(
      `/api/minutas/plantillas/${idPlantillaSeleccionada.value}/asignar`,
      {
        idDeportista: Number(idDeportistaSeleccionado.value),
        fechaInicio: fechaInicio.value,
        fechaFin: fechaFin.value
      }
    )

    mensajeExito.value = 'Minuta asignada correctamente.'

    idDeportistaSeleccionado.value = ''
    idPlantillaSeleccionada.value = ''
    fechaInicio.value = ''
    fechaFin.value = ''
  } catch (error) {
    console.error(error)
    mensajeError.value = 'No se pudo asignar la minuta.'
  } finally {
    asignando.value = false
  }
}

const cerrarSesion = () => {
  authStore.logout()
  router.push('/login')
}

watch(idDeportistaSeleccionado, nuevoId => {
  cargarFichaNutricional(nuevoId)
})

onMounted(() => {
  if (!authStore.idUsuario) {
    router.push('/login')
    return
  }

  cargarDeportistas()
  buscarPlantillas()
})
</script>

<template>
  <div class="min-vh-100 bg-light">
    <nav class="navbar navbar-dark bg-success shadow-sm">
      <div class="container">
        <span class="navbar-brand fw-bold">
          <i class="bi bi-heart-pulse-fill me-2"></i>
          Panel del nutricionista
        </span>

        <button
          class="btn btn-outline-light"
          type="button"
          @click="cerrarSesion"
        >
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

      <CrearPlantillaForm
        :id-nutricionista="idNutricionista"
        @creada="buscarPlantillas"
      />

      <div class="row g-4">
        <!-- Deportistas monitoreados -->
        <div class="col-lg-5">
          <div class="card border-0 shadow-sm h-100">
            <div class="card-header bg-white py-3">
              <h5 class="mb-0">
                <i class="bi bi-people-fill text-success me-2"></i>
                Deportistas monitoreados
              </h5>
            </div>

            <div class="card-body">
              <div
                v-if="cargandoDeportistas"
                class="text-center py-5"
              >
                <div class="spinner-border text-success"></div>
              </div>

              <div
                v-else-if="deportistas.length === 0"
                class="text-center text-secondary py-5"
              >
                No tienes deportistas asignados.
              </div>

              <div v-else class="list-group">
                <label
                  v-for="deportista in deportistas"
                  :key="deportista.idUsuario"
                  class="list-group-item list-group-item-action"
                >
                  <div class="d-flex align-items-start gap-3">
                    <input
                      v-model="idDeportistaSeleccionado"
                      class="form-check-input mt-2"
                      type="radio"
                      name="deportista"
                      :value="deportista.idUsuario"
                    />

                    <div>
                      <div class="fw-semibold">
                        {{ deportista.nombreUsuario }}
                        {{ deportista.apellidoUsuario }}
                      </div>

                      <small class="text-secondary">
                        Nivel: {{ deportista.nivelFisico }}
                        · Edad: {{ deportista.edad }}
                      </small>
                    </div>
                  </div>
                </label>
              </div>
            </div>
          </div>
        </div>

        <!-- Plantillas -->
        <div class="col-lg-7">
          <div class="card border-0 shadow-sm h-100">
            <div class="card-header bg-white py-3">
              <h5 class="mb-0">
                <i class="bi bi-journal-medical text-success me-2"></i>
                Plantillas de minutas
              </h5>
            </div>

            <div class="card-body">
              <form
                class="input-group mb-3"
                @submit.prevent="buscarPlantillas"
              >
                <input
                  v-model="busqueda"
                  class="form-control"
                  type="search"
                  placeholder="Buscar plantilla por nombre"
                />

                <button class="btn btn-success" type="submit">
                  <i class="bi bi-search"></i>
                  Buscar
                </button>
              </form>

              <div
                v-if="cargandoPlantillas"
                class="text-center py-5"
              >
                <div class="spinner-border text-success"></div>
              </div>

              <div
                v-else-if="plantillas.length === 0"
                class="text-center text-secondary py-5"
              >
                No se encontraron plantillas.
              </div>

              <div v-else class="row g-3">
                <div
                  v-for="plantilla in plantillas"
                  :key="plantilla.idMinuta"
                  class="col-md-6"
                >
                  <div
                    class="card h-100 plantilla-card"
                    :class="{
                      seleccionada:
                        Number(idPlantillaSeleccionada) ===
                        plantilla.idMinuta
                    }"
                  >
                    <div class="card-body">
                      <div class="d-flex justify-content-between gap-3">
                        <label class="d-flex gap-2 flex-grow-1 seleccion-plantilla">
                          <input
                            v-model="idPlantillaSeleccionada"
                            class="form-check-input mt-1"
                            type="radio"
                            name="plantilla"
                            :value="plantilla.idMinuta"
                          />

                          <div>
                            <h6 class="mb-1">
                              {{ plantilla.nombre }}
                            </h6>

                            <small class="text-secondary">
                              {{ plantilla.dias?.length || 0 }}
                              día(s) alimenticio(s)
                            </small>
                          </div>
                        </label>

                        <div class="d-flex gap-1 align-self-start">
                          <button
                            class="btn btn-sm btn-outline-success"
                            type="button"
                            title="Ver contenido"
                            @click="alternarDetallePlantilla(plantilla.idMinuta)"
                          >
                            <i
                              class="bi"
                              :class="
                                idPlantillaDetalle === plantilla.idMinuta
                                  ? 'bi-chevron-up'
                                  : 'bi-eye'
                              "
                            ></i>
                          </button>

                          <button
                            class="btn btn-sm btn-outline-danger"
                            type="button"
                            title="Eliminar plantilla"
                            :disabled="eliminandoPlantilla === plantilla.idMinuta"
                            @click="eliminarPlantilla(plantilla)"
                          >
                            <span
                              v-if="eliminandoPlantilla === plantilla.idMinuta"
                              class="spinner-border spinner-border-sm"
                            ></span>
                            <i v-else class="bi bi-trash"></i>
                          </button>
                        </div>
                      </div>
                    </div>

                    <div
                      v-if="idPlantillaDetalle === plantilla.idMinuta"
                      class="border-top p-3 bg-light detalle-plantilla"
                    >
                      <div
                        v-for="dia in plantilla.dias"
                        :key="dia.idDiaAlimenticio || dia.diaSemana"
                        class="mb-3 last-margin-zero"
                      >
                        <div class="d-flex justify-content-between mb-2">
                          <strong>{{ dia.diaSemana }}</strong>
                          <span class="badge text-bg-success">
                            {{ dia.caloriasTotales }} kcal
                          </span>
                        </div>

                        <ul class="list-group list-group-flush rounded border">
                          <li
                            v-for="comida in dia.comidas"
                            :key="comida.idComida"
                            class="list-group-item px-3 py-2"
                          >
                            <div class="d-flex justify-content-between">
                              <strong>{{ comida.nombre }}</strong>
                              <span class="text-secondary">
                                {{ comida.horario?.substring(0, 5) }}
                              </span>
                            </div>

                            <small class="text-secondary">
                              {{
                                comida.alimentos
                                  ?.map(alimento => alimento.nombre)
                                  .join(', ') || 'Sin alimentos'
                              }}
                            </small>
                          </li>
                        </ul>
                      </div>

                      <div
                        v-if="!plantilla.dias?.length"
                        class="text-secondary"
                      >
                        Esta plantilla no tiene días configurados.
                      </div>
                    </div>
                  </div>
                </div>
              </div>
            </div>
          </div>
        </div>
        <!-- Ficha informativa del deportista -->
        <div v-if="idDeportistaSeleccionado" class="col-12">
          <div class="card border-0 shadow-sm">
            <div class="card-header bg-white py-3">
              <h5 class="mb-0">
                <i class="bi bi-person-vcard text-success me-2"></i>
                Información del deportista
              </h5>
            </div>

            <div class="card-body">
              <div v-if="cargandoFicha" class="text-center py-4">
                <div class="spinner-border text-success"></div>
              </div>

              <div v-else-if="fichaNutricional" class="row g-4">
                <!-- Preferencias -->
                <div class="col-md-6">
                  <h6>Preferencias alimentarias</h6>

                  <div
                    v-if="!fichaNutricional.preferencias?.length"
                    class="text-secondary"
                  >
                    Sin preferencias registradas.
                  </div>

                  <ul v-else class="list-group">
                    <li
                      v-for="(preferencia, indice) in fichaNutricional.preferencias"
                      :key="indice"
                      class="list-group-item"
                    >
              <span
                class="badge me-2"
                :class="
                  preferencia.preferencia
                    ? 'text-bg-success'
                    : 'text-bg-danger'
                "
              >
                {{ preferencia.preferencia ? 'Prefiere' : 'Evitar' }}
              </span>

                      <strong>{{ preferencia.alimento }}</strong>

                      <div class="small text-secondary mt-1">
                        {{ preferencia.descripcion || 'Sin descripción' }}
                      </div>
                    </li>
                  </ul>
                </div>

                <!-- Limitaciones -->
                <div class="col-md-6">
                  <h6>Limitaciones</h6>

                  <div
                    v-if="!fichaNutricional.limitaciones?.length"
                    class="text-secondary"
                  >
                    Sin limitaciones registradas.
                  </div>

                  <ul v-else class="list-group">
                    <li
                      v-for="limitacion in fichaNutricional.limitaciones"
                      :key="limitacion.idLimitacion"
                      class="list-group-item"
                    >
                      <strong>
                        {{ limitacion.tipo || 'Limitación' }}
                      </strong>

                      <div>
                        {{ limitacion.descripcion || 'Sin descripción' }}
                      </div>

                      <small class="text-secondary">
                        Severidad:
                        {{ limitacion.severidad || 'No especificada' }}
                      </small>
                    </li>
                  </ul>
                </div>

                <!-- Meta personal -->
                <div class="col-md-6">
                  <h6>Meta personal vigente</h6>

                  <div
                    v-if="!fichaNutricional.metaPersonal"
                    class="text-secondary"
                  >
                    Sin meta personal registrada.
                  </div>

                  <div v-else class="border rounded p-3">
                    <div>
                      <strong>Tipo:</strong>
                      {{ fichaNutricional.metaPersonal.tipoMeta || 'No especificado' }}
                    </div>

                    <div>
                      <strong>Peso ideal:</strong>
                      {{ fichaNutricional.metaPersonal.pesoIdeal ?? 'Sin registro' }}
                      kg
                    </div>

                    <div>
                      <strong>Grasa objetivo:</strong>
                      {{
                        fichaNutricional.metaPersonal
                          .porcentajeGrasaObjetivo ?? 'Sin registro'
                      }}%
                    </div>

                    <div>
                      <strong>Estado:</strong>
                      {{ fichaNutricional.metaPersonal.estadoMeta || 'No especificado' }}
                    </div>
                  </div>
                </div>

                <!-- Registro corporal -->
                <div class="col-md-6">
                  <h6>Último registro corporal</h6>

                  <div
                    v-if="!fichaNutricional.ultimoRegistroCorporal"
                    class="text-secondary"
                  >
                    Sin registros corporales.
                  </div>

                  <div v-else class="border rounded p-3">
                    <div>
                      <strong>Fecha:</strong>
                      {{
                        fichaNutricional.ultimoRegistroCorporal
                          .fechaRegistroCorporal || 'Sin fecha'
                      }}
                    </div>

                    <div>
                      <strong>Peso:</strong>
                      {{
                        fichaNutricional.ultimoRegistroCorporal.peso ??
                        'Sin registro'
                      }} kg
                    </div>

                    <div>
                      <strong>IMC:</strong>
                      {{
                        fichaNutricional.ultimoRegistroCorporal.imc ??
                        'Sin registro'
                      }}
                    </div>

                    <div>
                      <strong>Grasa corporal:</strong>
                      {{
                        fichaNutricional.ultimoRegistroCorporal
                          .porcentajeGrasa ?? 'Sin registro'
                      }}%
                    </div>

                    <div>
                      <strong>Masa muscular:</strong>
                      {{
                        fichaNutricional.ultimoRegistroCorporal
                          .masaMuscular ?? 'Sin registro'
                      }}
                    </div>

                    <div>
                      <strong>Cintura:</strong>
                      {{
                        fichaNutricional.ultimoRegistroCorporal.cintura ??
                        'Sin registro'
                      }} cm
                    </div>
                  </div>
                </div>
              </div>
            </div>
          </div>
        </div>
        <!-- Asignación -->
        <div class="col-12">
          <div class="card border-0 shadow-sm">
            <div class="card-header bg-white py-3">
              <h5 class="mb-0">
                <i class="bi bi-calendar-check text-success me-2"></i>
                Asignar plantilla
              </h5>
            </div>

            <div class="card-body">
              <div
                v-if="plantillaSeleccionada"
                class="alert alert-light border"
              >
                Plantilla seleccionada:
                <strong>{{ plantillaSeleccionada.nombre }}</strong>
              </div>

              <form
                class="row g-3 align-items-end"
                @submit.prevent="asignarPlantilla"
              >
                <div class="col-md-4">
                  <label class="form-label">Fecha de inicio</label>
                  <input
                    v-model="fechaInicio"
                    class="form-control"
                    type="date"
                  />
                </div>

                <div class="col-md-4">
                  <label class="form-label">Fecha de término</label>
                  <input
                    v-model="fechaFin"
                    class="form-control"
                    type="date"
                  />
                </div>

                <div class="col-md-4">
                  <button
                    class="btn btn-success w-100"
                    type="submit"
                    :disabled="asignando"
                  >
                    <span
                      v-if="asignando"
                      class="spinner-border spinner-border-sm me-2"
                    ></span>

                    <i
                      v-else
                      class="bi bi-check-circle me-2"
                    ></i>

                    Asignar minuta
                  </button>
                </div>
              </form>
            </div>
          </div>
        </div>
      </div>
    </main>
  </div>
</template>

<style scoped>
.plantilla-card {
  transition:
    transform 0.15s ease,
    border-color 0.15s ease;
}

.seleccion-plantilla {
  cursor: pointer;
}

.detalle-plantilla {
  max-height: 360px;
  overflow-y: auto;
}

.last-margin-zero:last-child {
  margin-bottom: 0 !important;
}

.plantilla-card:hover {
  transform: translateY(-2px);
  border-color: #198754;
}

.plantilla-card.seleccionada {
  border: 2px solid #198754;
  background-color: #f0fff6;
}
</style>
