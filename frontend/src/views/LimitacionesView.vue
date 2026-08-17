<script setup>
import { onMounted, ref } from 'vue'
import { useRouter } from 'vue-router'
import api from '../services/api'

const router = useRouter()
const limitaciones = ref([])
const seleccionadas = ref([])
const cargando = ref(true)
const guardando = ref(false)
const error = ref('')
const exito = ref('')

const cargar = async () => {
  try {
    const { data } = await api.get('/api/deportistas/perfil')
    limitaciones.value = data.limitacionesDisponibles || []
    seleccionadas.value = (data.limitaciones || []).map(item => item.idLimitacion)
  } catch (e) {
    console.error(e)
    error.value = 'No fue posible cargar las limitaciones.'
  } finally {
    cargando.value = false
  }
}

const guardar = async () => {
  guardando.value = true
  error.value = ''
  exito.value = ''
  try {
    await api.put('/api/deportistas/perfil', {
      idsLimitaciones: seleccionadas.value
    })
    exito.value = 'Limitaciones actualizadas correctamente.'
  } catch (e) {
    console.error(e)
    error.value = 'No fue posible guardar las limitaciones.'
  } finally {
    guardando.value = false
  }
}

onMounted(cargar)
</script>

<template>
  <div class="page-wrapper">
    <main class="container py-5">
      <div class="mb-4">
        <h2 class="fw-bold title-color mb-1">Limitaciones</h2>
        <p class="text-muted mb-0">Selecciona las condiciones que deben considerar tus especialistas.</p>
      </div>

      <div class="card custom-card">
        <div class="card-header bg-white py-3">
          <h5 class="mb-0 fw-bold"><i class="bi bi-exclamation-triangle text-warning me-2"></i>Catálogo de limitaciones</h5>
        </div>
        <div class="card-body p-4">
          <div v-if="error" class="alert alert-danger">{{ error }}</div>
          <div v-if="exito" class="alert alert-success">{{ exito }}</div>
          <div v-if="cargando" class="text-center py-4">
            <div class="spinner-border text-primary"></div>
          </div>
          <div v-else-if="limitaciones.length === 0" class="text-muted text-center py-4">
            No hay limitaciones disponibles en el catálogo.
          </div>
          <div v-else class="row g-3">
            <div v-for="item in limitaciones" :key="item.idLimitacion" class="col-md-6">
              <label class="limitation-card d-flex gap-3 p-3 h-100">
                <input v-model="seleccionadas" class="form-check-input mt-1" type="checkbox" :value="item.idLimitacion" />
                <span>
                  <strong class="d-block">{{ item.descripcion }}</strong>
                  <small class="text-muted">Tipo: {{ item.tipo }} · Severidad: {{ item.severidad }}</small>
                </span>
              </label>
            </div>
          </div>

          <div class="d-flex flex-column flex-md-row gap-3 mt-4">
            <button type="button" class="btn btn-outline-secondary px-4" @click="router.push('/deportista/perfil')">
              <i class="bi bi-arrow-left me-2"></i>Volver al perfil
            </button>
            <button type="button" class="btn btn-primary-main flex-grow-1" :disabled="guardando || cargando" @click="guardar">
              <span v-if="guardando" class="spinner-border spinner-border-sm me-2"></span>
              Guardar limitaciones
            </button>
          </div>
        </div>
      </div>
    </main>
  </div>
</template>

<style scoped>
.page-wrapper { min-height: 100vh; background: #f8f9fa; }
.title-color { color: #2f4b7e; }
.custom-card { border: 0; border-radius: 1rem; box-shadow: 0 4px 16px rgba(47, 75, 126, .08); }
.limitation-card { cursor: pointer; border: 1px solid #dee2e6; border-radius: .75rem; transition: .2s; }
.limitation-card:hover { border-color: #577dc2; background: #f7f9fd; }
.btn-primary-main { color: white; border: 0; background: linear-gradient(135deg, #577dc2, #385ea3); }
</style>
