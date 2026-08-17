<script setup>
import { computed, onMounted, reactive, ref } from 'vue'
import { useRouter } from 'vue-router'
import api from '../services/api'

const router = useRouter()
const cargando = ref(true)
const guardando = ref(false)
const errorMsg = ref('')
const successMsg = ref('')
const hoy = new Date().toISOString().slice(0, 10)

const formulario = reactive({
  tipoMeta: '', pesoIdeal: 70, porcentajeGrasaObjetivo: 20,
  fechaInicio: hoy, fechaFin: '', estadoMeta: 'ACTIVA'
})

const canSubmit = computed(() =>
  formulario.tipoMeta.trim() !== '' && formulario.tipoMeta.length <= 10 &&
  formulario.estadoMeta.trim() !== '' && formulario.estadoMeta.length <= 10 &&
  Number(formulario.pesoIdeal) > 0 &&
  Number(formulario.porcentajeGrasaObjetivo) >= 0 &&
  Number(formulario.porcentajeGrasaObjetivo) <= 100 && formulario.fechaInicio !== ''
)

const cargar = async () => {
  try {
    const { data } = await api.get('/api/deportistas/perfil')
    if (data.metaPersonal) {
      Object.assign(formulario, data.metaPersonal)
      formulario.fechaFin = data.metaPersonal.fechaFin || ''
    }
  } catch (e) {
    console.error(e)
    errorMsg.value = 'No fue posible cargar la meta personal.'
  } finally { cargando.value = false }
}

const guardar = async () => {
  errorMsg.value = ''; successMsg.value = ''
  if (!canSubmit.value) { errorMsg.value = 'Revisa los campos ingresados.'; return }
  guardando.value = true
  try {
    const { data } = await api.put('/api/deportistas/perfil', {
      metaPersonal: {
        tipoMeta: formulario.tipoMeta.trim(),
        pesoIdeal: Number(formulario.pesoIdeal),
        porcentajeGrasaObjetivo: Number(formulario.porcentajeGrasaObjetivo),
        fechaInicio: formulario.fechaInicio,
        fechaFin: formulario.fechaFin || null,
        estadoMeta: formulario.estadoMeta.trim()
      }
    })
    if (data.metaPersonal) Object.assign(formulario, data.metaPersonal)
    formulario.fechaFin = data.metaPersonal?.fechaFin || ''
    successMsg.value = 'Meta personal guardada correctamente.'
  } catch (e) {
    console.error(e)
    errorMsg.value = e.response?.data?.message || 'No fue posible guardar la meta personal.'
  } finally { guardando.value = false }
}

onMounted(cargar)
</script>

<template>
  <div class="goal-wrapper">
    <main class="container py-5">
      <div class="mb-4 title-section">
        <h2 class="fw-bold mb-1">Meta personal</h2>
        <p class="text-muted mb-0">Define el objetivo que tus especialistas considerarán en tus planes.</p>
      </div>
      <div v-if="cargando" class="text-center py-5"><div class="spinner-border text-primary"></div></div>
      <div v-else class="card custom-card">
        <div class="card-header card-header-custom py-3">
          <h5 class="mb-0 fw-bold"><i class="bi bi-bullseye text-blue-main me-2"></i>Configurar meta</h5>
        </div>
        <form class="card-body p-4 p-md-5" @submit.prevent="guardar">
          <div v-if="errorMsg" class="alert alert-danger">{{ errorMsg }}</div>
          <div v-if="successMsg" class="alert alert-success">{{ successMsg }}</div>
          <div class="row g-4">
            <div class="col-md-6">
              <label class="form-label fw-semibold">Tipo de meta</label>
              <input v-model.trim="formulario.tipoMeta" maxlength="10" class="form-control" placeholder="Ej: FUERZA" required />
              <div class="text-end text-muted small mt-1">{{ formulario.tipoMeta.length }}/10</div>
            </div>
            <div class="col-md-6">
              <label class="form-label fw-semibold">Estado</label>
              <select v-model="formulario.estadoMeta" class="form-select" required>
                <option value="ACTIVA">ACTIVA</option><option value="PAUSADA">PAUSADA</option><option value="CUMPLIDA">CUMPLIDA</option>
              </select>
            </div>
            <div class="col-md-6">
              <label class="form-label fw-semibold">Peso ideal</label>
              <div class="slider-container">
                <div class="d-flex justify-content-between mb-2"><span class="text-muted">Peso objetivo</span><span class="slider-value">{{ formulario.pesoIdeal }} kg</span></div>
                <input v-model.number="formulario.pesoIdeal" type="range" min="1" max="180" step="0.1" class="form-range" />
              </div>
            </div>
            <div class="col-md-6">
              <label class="form-label fw-semibold">Porcentaje de grasa objetivo</label>
              <div class="slider-container">
                <div class="d-flex justify-content-between mb-2"><span class="text-muted">Grasa objetivo</span><span class="slider-value">{{ formulario.porcentajeGrasaObjetivo }}%</span></div>
                <input v-model.number="formulario.porcentajeGrasaObjetivo" type="range" min="0" max="60" step="0.1" class="form-range" />
              </div>
            </div>
            <div class="col-md-6"><label class="form-label fw-semibold">Fecha de inicio</label><input v-model="formulario.fechaInicio" type="date" class="form-control" required /></div>
            <div class="col-md-6"><label class="form-label fw-semibold">Fecha de término (opcional)</label><input v-model="formulario.fechaFin" type="date" :min="formulario.fechaInicio" class="form-control" /></div>
          </div>
          <div class="d-flex flex-column flex-md-row gap-3 mt-4">
            <button type="button" class="btn btn-outline-secondary py-3 px-4" @click="router.push('/deportista/perfil')"><i class="bi bi-arrow-left me-2"></i>Volver al perfil</button>
            <button type="submit" class="btn btn-primary-main py-3 px-4 flex-grow-1 fw-bold" :disabled="!canSubmit || guardando"><span v-if="guardando" class="spinner-border spinner-border-sm me-2"></span>Guardar meta</button>
          </div>
        </form>
      </div>
    </main>
  </div>
</template>

<style scoped>
.goal-wrapper { min-height: 100vh; background: #f8f9fa; }
.title-section h2 { color: #2f4b7e; }.text-blue-main { color: #385ea3; }
.custom-card { border-radius: 1rem; box-shadow: 0 4px 16px rgba(47,75,126,.08); border: none; }
.card-header-custom { background: white; border-bottom: 1px solid rgba(0,0,0,.05); }
.slider-container { background: #f8f9fa; border-radius: .75rem; padding: 1.25rem; border: 1px solid rgba(47,75,126,.08); }
.slider-value { color: white; font-weight: 700; padding: .4rem .8rem; border-radius: .5rem; background: linear-gradient(135deg,#577dc2,#385ea3); }
.btn-primary-main { color: white; border: none; background: linear-gradient(135deg,#577dc2,#385ea3); }
</style>
