<script setup>
import { onMounted, reactive, ref } from 'vue'
import { useRouter } from 'vue-router'
import api from '../services/api'

const router = useRouter()
const cargando = ref(true)
const guardando = ref(false)
const error = ref('')
const exito = ref('')

const formulario = reactive({
  nombreUsuario: '',
  apellidoUsuario: '',
  correo: '',
  edad: null,
  sexo: '',
  altura: null,
  pesoKg: null,
  nivelFisico: '',
  rachaActual: 0
})

const cargarPerfil = async () => {
  cargando.value = true
  error.value = ''
  try {
    const { data } = await api.get('/api/deportistas/perfil')
    Object.assign(formulario, data)
  } catch (e) {
    console.error(e)
    error.value = 'No fue posible cargar tus datos personales.'
  } finally {
    cargando.value = false
  }
}

const guardar = async () => {
  error.value = ''
  exito.value = ''
  guardando.value = true
  try {
    const { data } = await api.put('/api/deportistas/perfil', {
      nombreUsuario: formulario.nombreUsuario,
      apellidoUsuario: formulario.apellidoUsuario,
      edad: Number(formulario.edad),
      sexo: formulario.sexo,
      altura: Number(formulario.altura),
      pesoKg: Number(formulario.pesoKg),
      nivelFisico: formulario.nivelFisico
    })
    Object.assign(formulario, data)
    exito.value = 'Datos personales actualizados correctamente.'
  } catch (e) {
    console.error(e)
    error.value = e.response?.data?.message || 'No fue posible guardar los cambios.'
  } finally {
    guardando.value = false
  }
}

onMounted(cargarPerfil)
</script>

<template>
  <div class="page-wrapper">
    <main class="container py-5">
      <div class="mb-4">
        <h2 class="fw-bold title-color mb-1">Datos personales</h2>
        <p class="text-muted mb-0">Consulta y actualiza la información de tu perfil.</p>
      </div>

      <div v-if="cargando" class="text-center py-5">
        <div class="spinner-border text-primary" role="status"></div>
      </div>

      <div v-else class="card custom-card">
        <div class="card-header bg-white py-3">
          <h5 class="mb-0 fw-bold">
            <i class="bi bi-person-vcard text-blue-main me-2"></i>
            Información del deportista
          </h5>
        </div>

        <form class="card-body p-4" @submit.prevent="guardar">
          <div v-if="error" class="alert alert-danger">{{ error }}</div>
          <div v-if="exito" class="alert alert-success">{{ exito }}</div>

          <div class="row g-3">
            <div class="col-md-6">
              <label class="form-label">Nombre</label>
              <input v-model.trim="formulario.nombreUsuario" class="form-control" required />
            </div>
            <div class="col-md-6">
              <label class="form-label">Apellido</label>
              <input v-model.trim="formulario.apellidoUsuario" class="form-control" required />
            </div>
            <div class="col-md-6">
              <label class="form-label">Correo</label>
              <input :value="formulario.correo" class="form-control" disabled />
            </div>
            <div class="col-md-3">
              <label class="form-label">Edad</label>
              <input v-model.number="formulario.edad" type="number" min="1" max="120" class="form-control" required />
            </div>
            <div class="col-md-3">
              <label class="form-label">Sexo</label>
              <select v-model="formulario.sexo" class="form-select" required>
                <option value="">Seleccionar</option>
                <option value="Masculino">Masculino</option>
                <option value="Femenino">Femenino</option>
                <option value="Otro">Otro</option>
              </select>
            </div>
            <div class="col-md-4">
              <label class="form-label">Altura (m)</label>
              <input v-model.number="formulario.altura" type="number" min="0.5" max="3" step="0.01" class="form-control" required />
            </div>
            <div class="col-md-4">
              <label class="form-label">Peso (kg)</label>
              <input v-model.number="formulario.pesoKg" type="number" min="1" step="0.1" class="form-control" required />
            </div>
            <div class="col-md-4">
              <label class="form-label">Nivel físico</label>
              <select v-model="formulario.nivelFisico" class="form-select" required>
                <option value="">Seleccionar</option>
                <option value="Principiante">Principiante</option>
                <option value="Intermedio">Intermedio</option>
                <option value="Avanzado">Avanzado</option>
              </select>
            </div>
            <div class="col-md-4">
              <label class="form-label">Racha actual</label>
              <input :value="formulario.rachaActual" class="form-control" disabled />
            </div>
          </div>

          <div class="d-flex flex-column flex-md-row gap-3 mt-4">
            <button type="button" class="btn btn-outline-secondary px-4" @click="router.push('/deportista/perfil')">
              <i class="bi bi-arrow-left me-2"></i>Volver al perfil
            </button>
            <button type="submit" class="btn btn-primary-main flex-grow-1" :disabled="guardando">
              <span v-if="guardando" class="spinner-border spinner-border-sm me-2"></span>
              Guardar cambios
            </button>
          </div>
        </form>
      </div>
    </main>
  </div>
</template>

<style scoped>
.page-wrapper { min-height: 100vh; background: #f8f9fa; }
.title-color { color: #2f4b7e; }
.text-blue-main { color: #385ea3; }
.custom-card { border: 0; border-radius: 1rem; box-shadow: 0 4px 16px rgba(47, 75, 126, .08); }
.btn-primary-main { color: white; border: 0; background: linear-gradient(135deg, #577dc2, #385ea3); }
</style>
