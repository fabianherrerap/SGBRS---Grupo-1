<script setup>
import { ref, computed } from 'vue';
import api from '../services/api';

// Variables del formulario
const alimento = ref('');
const preferencia = ref('');
const comentario = ref('');

// Variables de estado
const errorMsg = ref('');
const successMsg = ref('');

// Opciones de preferencia
const preferencias = [
  {
    id: 'ME_GUSTA',
    label: 'Me gusta',
    icon: 'bi-emoji-smile-fill'
  },
  {
    id: 'NEUTRAL',
    label: 'Neutral',
    icon: 'bi-emoji-neutral-fill'
  },
  {
    id: 'NO_ME_GUSTA',
    label: 'No me gusta',
    icon: 'bi-emoji-frown-fill'
  }
];

const selectPreferencia = (preferenciaId) => {
  preferencia.value = preferenciaId;
};

// El botón se habilita cuando los campos obligatorios están completos
const canSubmit = computed(() => {
  return alimento.value.trim() && preferencia.value;
});

const handleRegister = async () => {
  errorMsg.value = '';
  successMsg.value = '';

  // Validación
  if (!alimento.value.trim()) {
    errorMsg.value = 'Debe ingresar un alimento.';
    return;
  }

  if (!preferencia.value) {
    errorMsg.value = 'Debe seleccionar una preferencia.';
    return;
  }

  try {
    /*
     * Por ahora utilizamos estos nombres como ejemplo.
     * Cuando revisemos tu Controller de Spring Boot,
     * ajustaremos el endpoint y los campos exactamente
     * a lo que espera tu backend.
     */
    await api.post('/api/preferencias-alimentarias', {
      alimento: alimento.value,
      preferencia: preferencia.value,
      comentario: comentario.value
    });

    successMsg.value = '¡Preferencia alimentaria registrada con éxito!';

    // Limpiar formulario
    alimento.value = '';
    preferencia.value = '';
    comentario.value = '';

  } catch (error) {
    console.error('Error al registrar preferencia:', error);

    if (error.response?.status === 400) {
      errorMsg.value =
        error.response.data || 'Los datos ingresados no son válidos.';
    } else if (error.code === 'ERR_NETWORK') {
      errorMsg.value = 'No se pudo conectar con el servidor.';
    } else {
      errorMsg.value =
        'Ocurrió un error al registrar la preferencia. Intente más tarde.';
    }
  }
};
</script>

<template>
  <div class="container-fluid p-0 food-wrapper py-5">
    <div class="row g-0 h-100 justify-content-center align-items-center">

      <div class="col-12 col-md-8 col-lg-6 col-xl-5 rounded-4 overflow-hidden">

        <div class="w-100 px-4 py-5 px-md-5 bg-white rounded-4 shadow-lg">

          <!-- Título -->
          <div class="text-center mb-4">
            <h2 class="fw-bold text-dark">
              Preferencia alimentaria
            </h2>

            <p class="text-muted small">
              Registra tus preferencias por los alimentos
            </p>
          </div>

          <!-- Alimento -->
          <div class="mb-4">

            <label class="form-label fw-semibold text-muted small">
              Alimento
            </label>

            <input
              v-model="alimento"
              type="text"
              class="form-control py-2"
              placeholder="Ej: Pollo, arroz, manzana..."
              required
            />

          </div>

          <!-- Preferencia -->
          <p class="fw-semibold text-dark mb-2 small">
            ¿Qué opinas de este alimento?
          </p>

          <div class="row g-2 mb-4">

            <div
              class="col-4"
              v-for="opcion in preferencias"
              :key="opcion.id"
            >

              <button
                type="button"
                @click="selectPreferencia(opcion.id)"
                :class="[
                  'btn w-100 d-flex flex-column align-items-center justify-content-center gap-1 py-3 px-1 rounded-3 h-100',
                  preferencia === opcion.id
                    ? 'btn-dark border-dark'
                    : 'btn-outline-secondary'
                ]"
              >

                <i
                  class="bi fs-4"
                  :class="opcion.icon"
                ></i>

                <span
                  class="small fw-semibold"
                  style="font-size: 0.75rem;"
                >
                  {{ opcion.label }}
                </span>

              </button>

            </div>

          </div>

          <!-- Comentario -->
          <div class="mb-4">

            <label class="form-label fw-semibold text-muted small">
              Comentario
              <span class="text-muted fw-normal">
                (opcional)
              </span>
            </label>

            <textarea
              v-model="comentario"
              class="form-control"
              rows="3"
              placeholder="Puedes agregar algún comentario sobre este alimento..."
            ></textarea>

          </div>

          <!-- Formulario -->
          <form @submit.prevent="handleRegister">

            <button
              type="submit"
              :disabled="!canSubmit"
              class="btn btn-dark w-100 py-3 d-flex align-items-center justify-content-center gap-2 fw-bold shadow-sm"
            >

              <i class="bi bi-heart-fill"></i>

              Registrar preferencia

            </button>

          </form>

          <!-- Mensajes -->
          <div class="mt-4 text-center small">

            <!-- Error -->
            <transition name="fade">

              <div
                v-if="errorMsg"
                class="alert alert-danger py-2 mb-3 border-0 bg-danger-subtle text-danger fw-semibold"
                role="alert"
              >

                <i class="bi bi-exclamation-circle-fill me-2"></i>

                {{ errorMsg }}

              </div>

            </transition>

            <!-- Éxito -->
            <transition name="fade">

              <div
                v-if="successMsg"
                class="alert alert-success py-2 mb-3 border-0 bg-success-subtle text-success fw-semibold"
                role="alert"
              >

                <i class="bi bi-check-circle-fill me-2"></i>

                {{ successMsg }}

              </div>

            </transition>

          </div>

        </div>
      </div>
    </div>
  </div>
</template>

<style scoped>

.food-wrapper {
  min-height: 100vh;

  background:
    linear-gradient(
      135deg,
      #577dc2,
      #2f4b7e
    );
}

/* Animación de mensajes */

.fade-enter-active,
.fade-leave-active {
  transition: opacity 0.3s ease;
}

.fade-enter-from,
.fade-leave-to {
  opacity: 0;
}

</style>
