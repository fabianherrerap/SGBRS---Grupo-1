<script setup>
import { ref, computed } from 'vue';
import { useRouter } from 'vue-router';
import api from '../services/api';

const router = useRouter();

const edad = ref('');
const sexo = ref('');
const altura = ref('');
const pesoKg = ref('');
const nivelFisico = ref('');
const errorMsg = ref('');
const successMsg = ref('');
const submitting = ref(false);

const nivelesFisicos = [
  { id: 'principiante', label: 'Principiante' },
  { id: 'intermedio', label: 'Intermedio' },
  { id: 'avanzado', label: 'Avanzado' },
];

const canSubmit = computed(() =>
  edad.value && pesoKg.value && altura.value && sexo.value && nivelFisico.value
);

const handleSubmit = async () => {
  errorMsg.value = '';
  successMsg.value = '';

  if (!canSubmit.value) {
    errorMsg.value = 'Completa todos los campos antes de continuar.';
    return;
  }

  if (edad.value <= 0 || pesoKg.value <= 0 || altura.value <= 0) {
    errorMsg.value = 'La edad, el peso y la altura deben ser valores positivos.';
    return;
  }

  submitting.value = true;

  try {
    await api.post('/api/deportistas/datos-fisicos', {
      edad: parseInt(edad.value),
      pesoKg: parseFloat(pesoKg.value),
      altura: parseFloat(altura.value),
      sexo: sexo.value,
      nivelFisico: nivelFisico.value
    });

    successMsg.value = '¡Datos guardados correctamente!';
    setTimeout(() => {
      router.push('/deportista');
    }, 1200);

  } catch (error) {
    console.error("Error al guardar datos físicos:", error);
    if (error.response?.status === 401) {
      errorMsg.value = 'Tu sesión expiró, vuelve a iniciar sesión.';
    } else if (error.code === 'ERR_NETWORK') {
      errorMsg.value = 'No se pudo conectar con el servidor.';
    } else {
      errorMsg.value = 'Ocurrió un error al guardar tus datos. Intenta de nuevo.';
    }
  } finally {
    submitting.value = false;
  }
};
</script>

<template>
    <div class="container-fluid p-0 datos-wrapper">

        <div class="row g-0 h-100 justify-content-center align-items-center py-5">

            <div class="col-11 col-sm-8 col-md-6 col-lg-5 col-xl-4 rounded-4 overflow-hidden">

                <div class="w-100 px-4 py-5 px-md-5 bg-white rounded-4 shadow-lg">

                    <div class="text-center mb-4">
                        <h2 class="fw-bold text-dark">Cuéntanos sobre ti</h2>
                        <p class="text-muted small">Estos datos nos ayudan a personalizar tu experiencia</p>
                    </div>

                    <form autocomplete="off" @submit.prevent="handleSubmit">

                        <div class="mb-3">
                            <label class="form-label fw-semibold text-muted small">Edad</label>
                            <input v-model="edad" type="number" step="1" min="0"
                                class="form-control form-control-lg fs-6 py-3"
                                placeholder="25" required />
                        </div>

                        <div class="row g-3 mb-3">
                            <div class="col-6">
                                <label class="form-label fw-semibold text-muted small">Peso (kg)</label>
                                <input v-model="pesoKg" type="number" step="0.1" min="0"
                                    class="form-control form-control-lg fs-6 py-3"
                                    placeholder="70" required />
                            </div>

                            <div class="col-6">
                                <label class="form-label fw-semibold text-muted small">Altura (cm)</label>
                                <input v-model="altura" type="number" step="0.1" min="0"
                                    class="form-control form-control-lg fs-6 py-3"
                                    placeholder="175" required />
                            </div>
                        </div>

                        <div class="mb-3">
                            <label class="form-label fw-semibold text-muted small">Sexo</label>
                            <select v-model="sexo" class="form-select form-select-lg fs-6 py-3" required>
                                <option value="" disabled>Selecciona una opción</option>
                                <option value="masculino">Masculino</option>
                                <option value="femenino">Femenino</option>
                                <option value="otro">Otro</option>
                            </select>
                        </div>

                        <div class="mb-4">
                            <label class="form-label fw-semibold text-muted small">Nivel físico</label>
                            <div class="d-flex gap-2">
                                <button
                                    v-for="nivel in nivelesFisicos"
                                    :key="nivel.id"
                                    type="button"
                                    @click="nivelFisico = nivel.id"
                                    :class="[
                                        'btn flex-fill py-2',
                                        nivelFisico === nivel.id ? 'btn-dark' : 'btn-outline-secondary'
                                    ]"
                                >
                                    {{ nivel.label }}
                                </button>
                            </div>
                        </div>

                        <button type="submit" :disabled="!canSubmit || submitting"
                            class="btn btn-dark w-100 py-3 d-flex align-items-center justify-content-center gap-2 fw-bold shadow-sm">
                            <span v-if="submitting" class="spinner-border spinner-border-sm"></span>
                            {{ submitting ? 'Guardando...' : 'Continuar' }}
                        </button>
                    </form>

                    <div class="mt-4 text-center small">
                        <div v-if="errorMsg"
                            class="alert alert-danger py-2 mb-0 border-0 bg-danger-subtle text-danger fw-semibold"
                            role="alert">
                            <i class="bi bi-exclamation-circle-fill me-2"></i>{{ errorMsg }}
                        </div>

                        <div v-if="successMsg"
                            class="alert alert-success py-2 mb-0 border-0 bg-success-subtle text-success fw-semibold"
                            role="alert">
                            <i class="bi bi-check-circle-fill me-2"></i>{{ successMsg }}
                        </div>
                    </div>

                </div>
            </div>
        </div>
    </div>
</template>

<style scoped>
.datos-wrapper {
  min-height: 100vh;
  background: linear-gradient(135deg, #577dc2, #385ea3);
}

.datos-wrapper .col-11 {
  max-width: 460px;
}
</style>
