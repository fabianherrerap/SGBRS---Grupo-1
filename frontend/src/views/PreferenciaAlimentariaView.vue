<script setup>
import { ref, computed } from 'vue';
import { useRouter } from 'vue-router';
import api from '../services/api';

const router = useRouter();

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

// Botón habilitado cuando los campos obligatorios están completos
const canSubmit = computed(() => {
  return alimento.value.trim() && preferencia.value;
});

const volverPerfil = () => {
  router.push('/deportista/perfil');
};

const handleRegister = async () => {
  errorMsg.value = '';
  successMsg.value = '';

  // Validaciones
  if (!alimento.value.trim()) {
    errorMsg.value = 'Debe ingresar un alimento.';
    return;
  }

  if (!preferencia.value) {
    errorMsg.value = 'Debe seleccionar una preferencia.';
    return;
  }

  try {

    await api.post('/api/preferencias-alimentarias', {
      alimento: alimento.value.trim(),
      preferencia: preferencia.value,
      descripcion: comentario.value
    });

    successMsg.value =
      '¡Preferencia alimentaria registrada con éxito!';

    // Limpiar formulario
    alimento.value = '';
    preferencia.value = '';
    comentario.value = '';

  } catch (error) {

    console.error('Error al registrar preferencia:', error);

    if (error.response?.status === 400) {

      errorMsg.value =
        error.response.data?.error ||
        'Los datos ingresados no son válidos.';

    } else if (error.code === 'ERR_NETWORK') {

      errorMsg.value =
        'No se pudo conectar con el servidor.';

    } else {

      errorMsg.value =
        'Ocurrió un error al registrar la preferencia. Intente más tarde.';

    }
  }
};
</script>


<template>

  <div class="food-wrapper">

    <!-- ================= NAVBAR ================= -->

    <nav class="navbar navbar-expand-lg navbar-dark bg-navbar-blue shadow-sm">

      <div class="container">

        <!-- Logo -->

        <span
          class="navbar-brand fw-bold"
          style="cursor: default;"
        >

          <i class="bi bi-person-arms-up fs-4 me-2"></i>

          SGBRS

        </span>


        <!-- Botón volver -->

        <button
          class="btn btn-outline-light"
          type="button"
          @click="volverPerfil"
        >

          <i class="bi bi-arrow-left me-1"></i>

          Volver al perfil

        </button>

      </div>

    </nav>


    <!-- ================= CONTENIDO ================= -->

    <main class="container py-5">

      <!-- Encabezado -->

      <div class="title-section mb-4">

        <h2 class="fw-bold mb-1">
          Preferencia alimentaria
        </h2>

        <p class="text-muted mb-0">
          Registra tus gustos y preferencias sobre los alimentos.
        </p>

      </div>


      <!-- ================= TARJETA ================= -->

      <div class="card custom-card">

        <!-- Header -->

        <div class="card-header card-header-custom p-4">

          <div class="d-flex align-items-center gap-3">

            <div
              class="icon-circle bg-blue-subtle text-blue-main
                     d-flex align-items-center justify-content-center"
            >

              <i class="bi bi-heart-pulse-fill fs-3"></i>

            </div>

            <div>

              <h4 class="fw-bold text-dark mb-1">
                Registrar preferencia
              </h4>

              <p class="text-muted mb-0">
                Indica cómo te relacionas con un determinado alimento.
              </p>

            </div>

          </div>

        </div>


        <!-- Body -->

        <div class="card-body p-4 p-md-5">

          <form @submit.prevent="handleRegister">

            <div class="row g-4">

              <!-- ================= ALIMENTO ================= -->

              <div class="col-12">

                <label
                  class="form-label fw-semibold text-dark"
                >
                  Alimento
                </label>

                <input
                  v-model="alimento"
                  type="text"
                  class="form-control form-control-lg"
                  placeholder="Ej: Pollo, arroz, manzana..."
                  required
                />

                <div class="form-text">
                  Ingresa el alimento que deseas registrar.
                </div>

              </div>


              <!-- ================= PREFERENCIA ================= -->

              <div class="col-12">

                <label
                  class="form-label fw-semibold text-dark mb-3"
                >
                  ¿Qué opinas de este alimento?
                </label>


                <div class="row g-3">

                  <div
                    class="col-md-4"
                    v-for="opcion in preferencias"
                    :key="opcion.id"
                  >

                    <button
                      type="button"
                      @click="selectPreferencia(opcion.id)"
                      :class="[
                        'preference-option btn w-100 d-flex flex-column align-items-center justify-content-center gap-2 py-4 rounded-3',
                        preferencia === opcion.id
                          ? 'selected-preference'
                          : ''
                      ]"
                    >

                      <i
                        class="bi fs-2"
                        :class="opcion.icon"
                      ></i>

                      <span class="fw-semibold">
                        {{ opcion.label }}
                      </span>

                    </button>

                  </div>

                </div>

              </div>


              <!-- ================= COMENTARIO ================= -->

              <div class="col-12">

                <label
                  class="form-label fw-semibold text-dark"
                >

                  Comentario

                  <span class="text-muted fw-normal">
                    (opcional)
                  </span>

                </label>

                <textarea
                  v-model="comentario"
                  class="form-control"
                  rows="5"
                  placeholder="Puedes agregar algún comentario sobre este alimento..."
                ></textarea>

              </div>


              <!-- ================= MENSAJES ================= -->

              <div class="col-12">

                <transition name="fade">

                  <div
                    v-if="errorMsg"
                    class="alert alert-danger border-0
                           bg-danger-subtle text-danger fw-semibold"
                    role="alert"
                  >

                    <i
                      class="bi bi-exclamation-circle-fill me-2"
                    ></i>

                    {{ errorMsg }}

                  </div>

                </transition>


                <transition name="fade">

                  <div
                    v-if="successMsg"
                    class="alert alert-success border-0
                           bg-success-subtle text-success fw-semibold"
                    role="alert"
                  >

                    <i
                      class="bi bi-check-circle-fill me-2"
                    ></i>

                    {{ successMsg }}

                  </div>

                </transition>

              </div>


              <!-- ================= BOTONES ================= -->

              <div
                class="col-12 d-flex flex-column flex-md-row
                       justify-content-end gap-2"
              >

                <button
                  type="button"
                  class="btn btn-outline-secondary px-4 py-3"
                  @click="volverPerfil"
                >

                  <i class="bi bi-arrow-left me-2"></i>

                  Cancelar

                </button>


                <button
                  type="submit"
                  :disabled="!canSubmit"
                  class="btn btn-dark px-5 py-3
                         fw-bold shadow-sm"
                >

                  <i class="bi bi-heart-fill me-2"></i>

                  Registrar preferencia

                </button>

              </div>

            </div>

          </form>

        </div>

      </div>

    </main>

  </div>

</template>


<style scoped>

/* =========================================
   FONDO GENERAL
========================================= */

.food-wrapper {

  min-height: 100vh;

  background-color: #f8f9fa;

}


/* =========================================
   NAVBAR
========================================= */

.bg-navbar-blue {

  background: linear-gradient(
    135deg,
    #577dc2,
    #385ea3
  );

}


/* =========================================
   TITULO
========================================= */

.title-section h2 {

  color: #2f4b7e;

}


/* =========================================
   TARJETA
========================================= */

.custom-card {

  border-radius: 1rem;

  box-shadow:
    0 4px 16px
    rgba(47, 75, 126, 0.08);

  border: none;

}


/* =========================================
   HEADER TARJETA
========================================= */

.card-header-custom {

  border-top-left-radius: 1rem;

  border-top-right-radius: 1rem;

  background-color: white;

  border-bottom:
    1px solid rgba(0, 0, 0, 0.05);

}


/* =========================================
   ICONO PRINCIPAL
========================================= */

.icon-circle {

  width: 65px;

  height: 65px;

  min-width: 65px;

  border-radius: 50%;

}


.bg-blue-subtle {

  background-color: #eef2fb;

}


.text-blue-main {

  color: #385ea3;

}


/* =========================================
   OPCIONES DE PREFERENCIA
========================================= */

.preference-option {

  border: 2px solid #dee2e6;

  background-color: white;

  color: #495057;

  transition:
    all 0.2s ease;

}


.preference-option:hover {

  border-color: #577dc2;

  transform: translateY(-2px);

  box-shadow:
    0 4px 10px
    rgba(47, 75, 126, 0.08);

}


.selected-preference {

  background:
    linear-gradient(
      135deg,
      #577dc2,
      #385ea3
    );

  border-color: #385ea3;

  color: white;

  box-shadow:
    0 4px 12px
    rgba(47, 75, 126, 0.2);

}


/* =========================================
   INPUTS
========================================= */

.form-control {

  border-radius: 0.6rem;

}


.form-control:focus {

  border-color: #577dc2;

  box-shadow:
    0 0 0 0.2rem
    rgba(87, 125, 194, 0.15);

}


/* =========================================
   ANIMACIONES
========================================= */

.fade-enter-active,
.fade-leave-active {

  transition:
    opacity 0.3s ease;

}


.fade-enter-from,
.fade-leave-to {

  opacity: 0;

}

</style>
