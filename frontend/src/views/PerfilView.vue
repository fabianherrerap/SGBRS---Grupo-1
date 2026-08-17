<script setup>
import { useRouter } from 'vue-router';
import { useAuthStore } from '../stores/auth';

const router = useRouter();
const authStore = useAuthStore();

const irA = (ruta) => {
  router.push(ruta);
};

const cerrarSesion = () => {
  authStore.logout();
  router.push('/login');
};

const opciones = [
  {
    id: 'registro-corporal',
    titulo: 'Registro corporal',
    descripcion: 'Registra y actualiza tus datos corporales.',
    icon: 'bi-person-bounding-box',
    ruta: '/deportista/registro-corporal'
  },
  {
    id: 'preferencia-alimentaria',
    titulo: 'Preferencias alimentarias',
    descripcion: 'Indica los alimentos que prefieres o consumes.',
    icon: 'bi-heart-pulse-fill',
    ruta: '/deportista/preferencia-alimentaria'
  },
  {
    id: 'limitaciones',
    titulo: 'Limitaciones',
    descripcion: 'Registra restricciones o limitaciones personales.',
    icon: 'bi-exclamation-triangle-fill',
    ruta: '/deportista/limitaciones'
  },
  {
    id: 'meta-personal',
    titulo: 'Meta personal',
    descripcion: 'Define un objetivo que quieras alcanzar.',
    icon: 'bi-bullseye',
    ruta: '/deportista/meta-personal'
  }
];
</script>

<template>
  <div class="perfil-wrapper">

    <!-- Navbar -->
    <nav class="navbar navbar-expand-lg navbar-dark bg-navbar-blue shadow-sm">
      <div class="container">

        <!-- Logo -->
        <span class="navbar-brand fw-bold" style="cursor: default;">
          <i class="bi bi-person-arms-up fs-4"></i>
          SGBRS
        </span>

        <!-- Navegación -->
        <div class="collapse navbar-collapse" id="navbarMenu">

          <ul class="navbar-nav me-auto mb-2 mb-lg-0 ms-lg-4">
            <li class="nav-item">
              <a
                class="nav-link fw-semibold d-flex align-items-center gap-1 px-3 rounded-5 custom-nav-link"
                href="#"
                @click.prevent="irA('/deportista')"
              >
                <i class="bi bi-house-fill"></i>
                Inicio
              </a>
            </li>

            <li class="nav-item">
              <a
                class="nav-link active fw-semibold d-flex align-items-center gap-1 px-3 rounded-5 custom-nav-link"
                href="#"
              >
                <i class="bi bi-person-fill"></i>
                Perfil
              </a>
            </li>
          </ul>

          <!-- Cerrar sesión -->
          <button
            class="btn btn-outline-light"
            type="button"
            @click="cerrarSesion"
          >
            <i class="bi bi-box-arrow-right me-1"></i>
            <span>Cerrar sesión</span>
          </button>

        </div>
      </div>
    </nav>


    <!-- Contenido -->
    <main class="container py-5">

      <!-- Título -->
      <div class="title-section mb-5">
        <h2 class="fw-bold mb-1">
          Perfil del deportista
        </h2>

        <p class="text-muted mb-0">
          Administra tu información personal y tus objetivos deportivos.
        </p>
      </div>


      <!-- Tarjetas -->
      <div class="row g-4">

        <div
          class="col-md-6"
          v-for="opcion in opciones"
          :key="opcion.id"
        >

          <div
            class="card custom-card profile-card h-100"
            @click="irA(opcion.ruta)"
          >

            <div class="card-body p-4">

              <div class="d-flex align-items-center gap-4">

                <!-- Icono -->
                <div
                  class="icon-circle bg-blue-subtle text-blue-main
                         d-flex align-items-center justify-content-center
                         shadow-sm flex-shrink-0"
                >
                  <i
                    class="bi fs-2"
                    :class="opcion.icon"
                  ></i>
                </div>

                <!-- Información -->
                <div class="flex-grow-1">

                  <h4 class="fw-bold text-dark mb-1">
                    {{ opcion.titulo }}
                  </h4>

                  <p class="text-muted mb-3">
                    {{ opcion.descripcion }}
                  </p>

                  <span class="action-link">
                    Registrar información
                    <i class="bi bi-arrow-right ms-1"></i>
                  </span>

                </div>

              </div>

            </div>

          </div>

        </div>

      </div>


      <!-- Información adicional -->
      <div class="card custom-card mt-4">

        <div class="card-body p-4">

          <div class="d-flex align-items-center gap-3">

            <div class="info-icon">
              <i class="bi bi-info-circle-fill"></i>
            </div>

            <div>
              <h6 class="fw-bold mb-1">
                Mantén tu información actualizada
              </h6>

              <p class="text-muted mb-0 small">
                Tus datos permiten personalizar tus planes de entrenamiento
                y alimentación de acuerdo con tus necesidades.
              </p>
            </div>

          </div>

        </div>

      </div>

    </main>

  </div>
</template>


<style scoped>

/* =========================================
   FONDO
========================================= */

.perfil-wrapper {
  min-height: 100vh;
  background-color: #f8f9fa;
}


/* =========================================
   NAVBAR
========================================= */

.bg-navbar-blue {
  background: linear-gradient(135deg, #577dc2, #385ea3);
}

.custom-nav-link {
  color: rgba(255, 255, 255, 0.8);
  transition: all 0.2s ease;
}

.custom-nav-link:hover {
  color: white;
  background-color: rgba(255, 255, 255, 0.1);
}


/* =========================================
   TÍTULO
========================================= */

.title-section h2 {
  color: #2f4b7e;
}


/* =========================================
   TARJETAS
========================================= */

.custom-card {
  border-radius: 1rem;
  box-shadow: 0 4px 16px rgba(47, 75, 126, 0.08);
  border: none;
  background-color: white;
}


/* =========================================
   TARJETAS DE PERFIL
========================================= */

.profile-card {
  cursor: pointer;
  transition: all 0.2s ease;
}

.profile-card:hover {
  transform: translateY(-5px);
  box-shadow: 0 8px 24px rgba(47, 75, 126, 0.15);
}


/* =========================================
   ICONOS
========================================= */

.icon-circle {
  width: 75px;
  height: 75px;
  min-width: 75px;
  border-radius: 50%;
}

.bg-blue-subtle {
  background-color: #eef2fb;
}

.text-blue-main {
  color: #385ea3;
}


/* =========================================
   LINK DE ACCIÓN
========================================= */

.action-link {
  color: #385ea3;
  font-weight: 600;
  font-size: 0.9rem;
}


/* =========================================
   INFORMACIÓN
========================================= */

.info-icon {
  width: 45px;
  height: 45px;
  min-width: 45px;

  border-radius: 50%;

  display: flex;
  align-items: center;
  justify-content: center;

  background-color: #eef2fb;
  color: #385ea3;
}

</style>
