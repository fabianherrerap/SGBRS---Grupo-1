<script setup>
import { computed, onMounted, ref, watch } from 'vue'
import api from '../services/api'

const props = defineProps({
  idNutricionista: {
    type: Number,
    required: true
  }
})

const emit = defineEmits(['creada'])

const alimentos = ref([])
const nombrePlantilla = ref('')
const diaSemana = ref('')
const caloriasTotales = ref('')
const nombreComida = ref('')
const horario = ref('')
const alimentosSeleccionados = ref([])
const diasPlantilla = ref([])

const cargando = ref(false)
const guardando = ref(false)
const mensajeExito = ref('')
const mensajeError = ref('')

const diasSemana = [
  'Lunes',
  'Martes',
  'Miércoles',
  'Jueves',
  'Viernes',
  'Sábado',
  'Domingo'
]

const diasOrdenados = computed(() =>
  [...diasPlantilla.value].sort(
    (diaA, diaB) =>
      diasSemana.indexOf(diaA.diaSemana) -
      diasSemana.indexOf(diaB.diaSemana)
  )
)

watch(diaSemana, nuevoDia => {
  const diaExistente = diasPlantilla.value.find(
    dia => dia.diaSemana === nuevoDia
  )

  caloriasTotales.value = diaExistente
    ? diaExistente.caloriasTotales
    : ''
})

const cargarAlimentos = async () => {
  cargando.value = true

  try {
    const respuesta = await api.get('/api/alimentos')
    alimentos.value = respuesta.data
  } catch (error) {
    console.error(error)
    mensajeError.value = 'No se pudieron cargar los alimentos.'
  } finally {
    cargando.value = false
  }
}

const obtenerNombreAlimento = idAlimento => {
  const alimento = alimentos.value.find(
    item => Number(item.idAlimento) === Number(idAlimento)
  )

  return alimento?.nombreAlimento || `Alimento ${idAlimento}`
}

const limpiarCamposComida = () => {
  nombreComida.value = ''
  horario.value = ''
  alimentosSeleccionados.value = []
}

const limpiarFormulario = () => {
  nombrePlantilla.value = ''
  diaSemana.value = ''
  caloriasTotales.value = ''
  diasPlantilla.value = []
  limpiarCamposComida()
}

const agregarComida = () => {
  mensajeExito.value = ''
  mensajeError.value = ''

  if (
    !diaSemana.value ||
    !caloriasTotales.value ||
    !nombreComida.value ||
    !horario.value ||
    alimentosSeleccionados.value.length === 0
  ) {
    mensajeError.value =
      'Completa el día, las calorías, la comida, el horario y los alimentos.'
    return
  }

  let dia = diasPlantilla.value.find(
    item => item.diaSemana === diaSemana.value
  )

  if (!dia) {
    dia = {
      diaSemana: diaSemana.value,
      caloriasTotales: Number(caloriasTotales.value),
      comidas: []
    }

    diasPlantilla.value.push(dia)
  } else {
    dia.caloriasTotales = Number(caloriasTotales.value)
  }

  dia.comidas.push({
    nombre: nombreComida.value.trim(),
    horario: `${horario.value}:00`,
    idsAlimentos: alimentosSeleccionados.value.map(Number)
  })

  mensajeExito.value =
    `Comida agregada a ${diaSemana.value}. Aún debes guardar la plantilla completa.`
  limpiarCamposComida()
}

const eliminarComida = (diaSemanaSeleccionado, indiceComida) => {
  const indiceDia = diasPlantilla.value.findIndex(
    dia => dia.diaSemana === diaSemanaSeleccionado
  )

  if (indiceDia === -1) return

  diasPlantilla.value[indiceDia].comidas.splice(indiceComida, 1)

  if (diasPlantilla.value[indiceDia].comidas.length === 0) {
    diasPlantilla.value.splice(indiceDia, 1)
  }
}

const eliminarDia = diaSemanaSeleccionado => {
  diasPlantilla.value = diasPlantilla.value.filter(
    dia => dia.diaSemana !== diaSemanaSeleccionado
  )
}

const crearPlantilla = async () => {
  mensajeExito.value = ''
  mensajeError.value = ''

  if (!nombrePlantilla.value.trim()) {
    mensajeError.value = 'Debes escribir el nombre de la plantilla.'
    return
  }

  if (diasPlantilla.value.length === 0) {
    mensajeError.value =
      'Debes agregar al menos una comida antes de guardar la plantilla.'
    return
  }

  guardando.value = true

  try {
    const datos = {
      idNutricionista: props.idNutricionista,
      nombre: nombrePlantilla.value.trim(),
      dias: diasOrdenados.value
    }

    const respuesta = await api.post(
      '/api/minutas/plantillas',
      datos
    )

    mensajeExito.value = 'Plantilla semanal creada correctamente.'
    limpiarFormulario()

    emit('creada', respuesta.data)
  } catch (error) {
    console.error(error)
    mensajeError.value = 'No se pudo crear la plantilla.'
  } finally {
    guardando.value = false
  }
}

onMounted(cargarAlimentos)
</script>

<template>
  <div class="card border-0 shadow-sm mb-4">
    <div class="card-header bg-white py-3">
      <h5 class="mb-0">
        <i class="bi bi-plus-circle text-success me-2"></i>
        Crear plantilla semanal
      </h5>
    </div>

    <div class="card-body">
      <div v-if="mensajeExito" class="alert alert-success">
        {{ mensajeExito }}
      </div>

      <div v-if="mensajeError" class="alert alert-danger">
        {{ mensajeError }}
      </div>

      <form class="row g-3" @submit.prevent="crearPlantilla">
        <div class="col-12">
          <label class="form-label">Nombre de la plantilla</label>
          <input
            v-model="nombrePlantilla"
            class="form-control"
            placeholder="Ej: Minuta semanal para aumentar masa muscular"
          />
        </div>

        <div class="col-12">
          <hr />
          <h6 class="mb-0">Agregar una comida</h6>
          <small class="text-secondary">
            Puedes agregar varias comidas al mismo día y luego continuar con otro día.
          </small>
        </div>

        <div class="col-md-4">
          <label class="form-label">Día</label>
          <select v-model="diaSemana" class="form-select">
            <option value="">Seleccionar</option>

            <option
              v-for="dia in diasSemana"
              :key="dia"
              :value="dia"
            >
              {{ dia }}
            </option>
          </select>
        </div>

        <div class="col-md-4">
          <label class="form-label">Calorías totales del día</label>
          <input
            v-model="caloriasTotales"
            class="form-control"
            type="number"
            min="0"
            placeholder="Ej: 1800"
          />
        </div>

        <div class="col-md-4">
          <label class="form-label">Nombre de la comida</label>
          <input
            v-model="nombreComida"
            class="form-control"
            placeholder="Ej: Desayuno"
          />
        </div>

        <div class="col-md-4">
          <label class="form-label">Horario</label>
          <input
            v-model="horario"
            class="form-control"
            type="time"
          />
        </div>

        <div class="col-12">
          <label class="form-label fw-semibold">Alimentos</label>

          <div v-if="cargando" class="spinner-border text-success"></div>

          <div v-else class="row g-2">
            <div
              v-for="alimento in alimentos"
              :key="alimento.idAlimento"
              class="col-md-4"
            >
              <label class="border rounded p-3 d-block alimento">
                <input
                  v-model="alimentosSeleccionados"
                  class="form-check-input me-2"
                  type="checkbox"
                  :value="alimento.idAlimento"
                />

                <strong>{{ alimento.nombreAlimento }}</strong>

                <small class="d-block text-secondary mt-1">
                  {{ alimento.calorias }} kcal
                </small>
              </label>
            </div>
          </div>
        </div>

        <div class="col-12 text-end">
          <button
            class="btn btn-outline-success px-4"
            type="button"
            @click="agregarComida"
          >
            <i class="bi bi-plus-lg me-2"></i>
            Agregar comida al día
          </button>
        </div>

        <div v-if="diasOrdenados.length > 0" class="col-12">
          <hr />
          <h6>Resumen de la plantilla</h6>

          <div class="row g-3">
            <div
              v-for="dia in diasOrdenados"
              :key="dia.diaSemana"
              class="col-lg-6"
            >
              <div class="border rounded h-100">
                <div class="d-flex justify-content-between align-items-center bg-light p-3">
                  <div>
                    <strong>{{ dia.diaSemana }}</strong>
                    <span class="badge text-bg-success ms-2">
                      {{ dia.caloriasTotales }} kcal
                    </span>
                  </div>

                  <button
                    class="btn btn-sm btn-outline-danger"
                    type="button"
                    title="Eliminar día"
                    @click="eliminarDia(dia.diaSemana)"
                  >
                    <i class="bi bi-trash"></i>
                  </button>
                </div>

                <ul class="list-group list-group-flush">
                  <li
                    v-for="(comida, indice) in dia.comidas"
                    :key="`${dia.diaSemana}-${indice}`"
                    class="list-group-item d-flex justify-content-between align-items-start"
                  >
                    <div>
                      <strong>{{ comida.nombre }}</strong>
                      <span class="text-secondary ms-2">
                        {{ comida.horario.substring(0, 5) }}
                      </span>

                      <small class="d-block text-secondary mt-1">
                        {{ comida.idsAlimentos.map(obtenerNombreAlimento).join(', ') }}
                      </small>
                    </div>

                    <button
                      class="btn btn-sm btn-link text-danger"
                      type="button"
                      title="Eliminar comida"
                      @click="eliminarComida(dia.diaSemana, indice)"
                    >
                      <i class="bi bi-x-lg"></i>
                    </button>
                  </li>
                </ul>
              </div>
            </div>
          </div>
        </div>

        <div class="col-12 text-end">
          <button
            class="btn btn-success px-4"
            type="submit"
            :disabled="guardando || diasOrdenados.length === 0"
          >
            <span
              v-if="guardando"
              class="spinner-border spinner-border-sm me-2"
            ></span>

            <i v-else class="bi bi-save me-2"></i>

            Guardar plantilla completa
          </button>
        </div>
      </form>
    </div>
  </div>
</template>

<style scoped>
.alimento {
  cursor: pointer;
  background-color: white;
}

.alimento:hover {
  border-color: #198754 !important;
  background-color: #f0fff6;
}
</style>
