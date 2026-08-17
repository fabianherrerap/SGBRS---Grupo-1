<script setup>
import { ref, computed } from 'vue';
import { useRouter } from 'vue-router';
import api from '../services/api';

const router = useRouter();

// Datos de la meta
const pesoIdeal = ref(70);
const porcentajeGrasaObjetivo = ref(20);
const descripcion = ref('');
const estadoActual = ref('');

// Mensajes
const errorMsg = ref('');
const successMsg = ref('');

const canSubmit = computed(() => {
  return (
    pesoIdeal.value >= 1 &&
    porcentajeGrasaObjetivo.value >= 10 &&
    descripcion.value.trim() !== '' &&
    estadoActual.value.trim() !== ''
  );
});

// Volver al perfil
const volverPerfil = () => {
  router.push('/deportista/perfil');
};

const cancelar = () => {
  pesoIdeal.value = 70;
  porcentajeGrasaObjetivo.value = 20;

  descripcion.value = '';
  estadoActual.value = '';

  errorMsg.value = '';
  successMsg.value = '';

  router.push('/deportista/perfil');
};

// Registrar meta
const handleRegister = async () => {
  errorMsg.value = '';
  successMsg.value = '';

  if (!canSubmit.value) {
    errorMsg.value = 'Debe completar todos los campos.';
    return;
  }

  try {
    await api.post('/api/metas', {
      pesoIdeal: Number(pesoIdeal.value),
      porcentajeGrasaObjetivo: Number(porcentajeGrasaObjetivo.value),
      descripcion: descripcion.value,
      estadoActual: estadoActual.value
    });

    successMsg.value = '¡Meta registrada con éxito!';

    // Limpiar formulario
    pesoIdeal.value = '';
    porcentajeGrasaObjetivo.value = '';
    descripcion.value = '';
    estadoActual.value = '';

  } catch (error) {
    console.error('Error al registrar meta:', error);

    if (error.response?.status === 400) {
      errorMsg.value =
        error.response.data || 'Los datos ingresados no son válidos.';
    } else if (error.code === 'ERR_NETWORK') {
      errorMsg.value = 'No se pudo conectar con el servidor.';
    } else {
      errorMsg.value =
        'Ocurrió un error al registrar la meta. Intente más tarde.';
    }
  }
};
</script>

<template>
  <div class="goal-wrapper">

    <main class="container py-5">

      <!-- Título -->
      <div class="mb-4 title-section">

        <h2 class="fw-bold mb-1">
          Meta personal
        </h2>

        <p class="text-muted mb-0">
          Define tus objetivos personales para realizar un seguimiento de tu progreso.
        </p>

      </div>

      <!-- Formulario -->
      <div class="card custom-card">

        <div class="card-header card-header-custom py-3">

          <h5 class="mb-0 fw-bold text-dark">
            <i class="bi bi-bullseye text-blue-main me-2"></i>
            Registrar meta
          </h5>

        </div>

        <div class="card-body p-4 p-md-5">

          <form @submit.prevent="handleRegister">

            <div class="row g-4">

              <!-- Peso ideal -->
              <div class="col-md-6">

                <label class="form-label fw-semibold text-muted small">
                  Peso ideal
                </label>

                <div class="slider-container">

                  <div class="d-flex align-items-center justify-content-between mb-2">

      <span class="text-muted small">
        Peso objetivo
      </span>

                    <span class="slider-value">
        {{ pesoIdeal }} kg
      </span>

                  </div>

                  <input
                    v-model.number="pesoIdeal"
                    type="range"
                    min="1"
                    max="180"
                    step="0.1"
                    class="form-range custom-range"
                  />

                  <div class="d-flex justify-content-between text-muted small">
                    <span>1 kg</span>
                    <span>180 kg</span>
                  </div>

                </div>

              </div>

              <!-- Porcentaje de grasa -->
              <div class="col-md-6">

                <label class="form-label fw-semibold text-muted small">
                  Porcentaje de grasa objetivo
                </label>

                <div class="slider-container">

                  <div class="d-flex align-items-center justify-content-between mb-2">

      <span class="text-muted small">
        Grasa objetivo
      </span>

                    <span class="slider-value">
        {{ porcentajeGrasaObjetivo }}%
      </span>

                  </div>

                  <input
                    v-model.number="porcentajeGrasaObjetivo"
                    type="range"
                    min="10"
                    max="45"
                    step="0.1"
                    class="form-range custom-range"
                  />

                  <div class="d-flex justify-content-between text-muted small">
                    <span>10%</span>
                    <span>45%</span>
                  </div>

                </div>

              </div>

              <!-- Descripción -->
              <div class="col-md-6">

                <label class="form-label fw-semibold text-muted small">
                  Descripción de la meta
                </label>

                <textarea
                  v-model="descripcion"
                  class="form-control"
                  rows="4"
                  maxlength="10"
                  placeholder="Ej: Ganar músculo"
                  required
                ></textarea>

                <div class="text-end text-muted small mt-1">
                  {{ descripcion.length }}/10
                </div>

              </div>

              <!-- Estado actual -->
              <div class="col-md-6">

                <label class="form-label fw-semibold text-muted small">
                  Estado actual
                </label>

                <textarea
                  v-model="estadoActual"
                  class="form-control"
                  rows="4"
                  maxlength="10"
                  placeholder="Ej: 80kg"
                  required
                ></textarea>

                <div class="text-end text-muted small mt-1">
                  {{ estadoActual.length }}/10
                </div>

              </div>

            </div>

            <!-- Mensajes -->
            <div class="mt-4">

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

            <!-- Botones -->
            <div class="d-flex flex-column flex-md-row gap-3 mt-4">

              <!-- Volver -->
              <button
                type="button"
                class="btn btn-outline-secondary py-3 px-4 fw-semibold"
                @click="volverPerfil"
              >

                <i class="bi bi-arrow-left me-2"></i>

                Volver al perfil

              </button>

              <!-- Cancelar -->
              <button
                type="button"
                class="btn btn-outline-danger py-3 px-4 fw-semibold"
                @click="cancelar"
              >

                <i class="bi bi-x-circle me-2"></i>

                Cancelar

              </button>

              <!-- Registrar -->
              <button
                type="submit"
                :disabled="!canSubmit"
                class="btn btn-primary-main py-3 px-4 fw-bold flex-grow-1"
              >

                <i class="bi bi-bullseye me-2"></i>

                Registrar meta

              </button>

            </div>

          </form>

        </div>

      </div>

    </main>

  </div>
</template>

<style scoped>

/* Fondo general */
.goal-wrapper {
  min-height: 100vh;
  background-color: #f8f9fa;
}

/* Título */
.title-section h2 {
  color: #2f4b7e;
}

/* Color principal */
.text-blue-main {
  color: #385ea3;
}

/* Botón principal */
.btn-primary-main {
  background: linear-gradient(
    135deg,
    #577dc2,
    #385ea3
  );

  color: white;
  border: none;
  border-radius: 0.5rem;

  transition: all 0.2s ease;
}

.btn-primary-main:hover {
  transform: translateY(-2px);
  box-shadow: 0 4px 10px rgba(47, 75, 126, 0.2);
}

.btn-primary-main:disabled {
  opacity: 0.6;
  transform: none;
  box-shadow: none;
}

/* Tarjeta */
.custom-card {
  border-radius: 1rem;
  box-shadow: 0 4px 16px rgba(47, 75, 126, 0.08);
  border: none;
}

/* Header */
.card-header-custom {
  border-top-left-radius: 1rem;
  border-top-right-radius: 1rem;

  background-color: white;

  border-bottom: 1px solid rgba(0, 0, 0, 0.05);
}

/* Iconos de los inputs */
.bg-blue-subtle {
  background-color: #eef2fb;
}

/* Inputs */
.form-control {
  border-color: #dee2e6;
}

.form-control:focus {
  border-color: #577dc2;
  box-shadow: 0 0 0 0.2rem rgba(87, 125, 194, 0.15);
}

/* Animación */
.fade-enter-active,
.fade-leave-active {
  transition: opacity 0.3s ease;
}

.fade-enter-from,
.fade-leave-to {
  opacity: 0;
}

/* Contenedor de los sliders */
.slider-container {
  background-color: #f8f9fa;
  border-radius: 0.75rem;
  padding: 1.25rem;
  border: 1px solid rgba(47, 75, 126, 0.08);
}

/* Valor actual */
.slider-value {
  background: linear-gradient(
    135deg,
    #577dc2,
    #385ea3
  );

  color: white;

  font-weight: 700;

  padding: 0.4rem 0.8rem;

  border-radius: 0.5rem;

  min-width: 75px;

  text-align: center;
}

/* Barra */
.custom-range {
  height: 1.5rem;
  cursor: pointer;
}

/* Barra cuando recibe foco */
.custom-range:focus {
  box-shadow: none;
}

/* Color de la barra */
.custom-range::-webkit-slider-thumb {
  background-color: #385ea3;
  width: 20px;
  height: 20px;
}

.custom-range::-moz-range-thumb {
  background-color: #385ea3;
  width: 20px;
  height: 20px;
  border: none;
}

</style>
