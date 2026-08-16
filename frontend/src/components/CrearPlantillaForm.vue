<script setup>
import { onMounted, ref } from 'vue'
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

const limpiarFormulario = () => {
  nombrePlantilla.value = ''
  diaSemana.value = ''
  caloriasTotales.value = ''
  nombreComida.value = ''
  horario.value = ''
  alimentosSeleccionados.value = []
}

const crearPlantilla = async () => {
  mensajeExito.value = ''
  mensajeError.value = ''

  if (
    !nombrePlantilla.value ||
    !diaSemana.value ||
    !caloriasTotales.value ||
    !nombreComida.value ||
    !horario.value ||
    alimentosSeleccionados.value.length === 0
  ) {
    mensajeError.value =
      'Debes completar todos los campos y seleccionar alimentos.'
    return
  }

  guardando.value = true

  try {
    const datos = {
      idNutricionista: props.idNutricionista,
      nombre: nombrePlantilla.value,
      dias: [
        {
          diaSemana: diaSemana.value,
          caloriasTotales: Number(caloriasTotales.value),
          comidas: [
            {
              nombre: nombreComida.value,
              horario: `${horario.value}:00`,
              idsAlimentos:
                alimentosSeleccionados.value.map(Number)
            }
          ]
        }
      ]
    }

    const respuesta = await api.post(
      '/api/minutas/plantillas',
      datos
    )

    mensajeExito.value = 'Plantilla creada correctamente.'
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
        Crear plantilla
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
        <div class="col-md-6">
          <label class="form-label">Nombre de la plantilla</label>
          <input
            v-model="nombrePlantilla"
            class="form-control"
            placeholder="Ej: Minuta para bajar de peso"
          />
        </div>

        <div class="col-md-3">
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

        <div class="col-md-3">
          <label class="form-label">Calorías totales</label>
          <input
            v-model="caloriasTotales"
            class="form-control"
            type="number"
            min="0"
            placeholder="Ej: 1800"
          />
        </div>

        <div class="col-md-6">
          <label class="form-label">Nombre de la comida</label>
          <input
            v-model="nombreComida"
            class="form-control"
            placeholder="Ej: Desayuno"
          />
        </div>

        <div class="col-md-3">
          <label class="form-label">Horario</label>
          <input
            v-model="horario"
            class="form-control"
            type="time"
          />
        </div>

        <div class="col-12">
          <label class="form-label fw-semibold">
            Alimentos
          </label>

          <div v-if="cargando" class="spinner-border text-success">
          </div>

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
            class="btn btn-success px-4"
            type="submit"
            :disabled="guardando"
          >
            <span
              v-if="guardando"
              class="spinner-border spinner-border-sm me-2"
            ></span>

            <i v-else class="bi bi-save me-2"></i>

            Guardar plantilla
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
