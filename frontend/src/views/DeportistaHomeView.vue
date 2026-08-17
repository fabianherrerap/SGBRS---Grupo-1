<script setup>
import { onMounted, reactive, ref } from 'vue';
import { useRouter } from 'vue-router';
import { useAuthStore } from '../stores/auth';
import api from '../services/api';

const router = useRouter();
const authStore = useAuthStore();

const racha = ref(0);
const catalogoLimitaciones = ref([]);
const limitacionesOriginales = ref(new Set());
const limitacionesSeleccionadas = ref(new Set());
const cargandoLimitaciones = ref(false);
const mensajeLimitaciones = ref('');
const errorLimitaciones = ref('');
const valoracion = reactive({ rutinaId: null, puntuacion: 5, comentario: '' });
const rutinasRecientes = ref([]);
const cargandoRutinas = ref(false);
const mensajeValoracion = ref('');
const errorValoracion = ref('');
const guardandoValoracion = ref(false);

const secciones = [
  { id: 'perfil', label: 'Perfil', icon: 'bi-person-fill', ruta: '/deportista/perfil' },
];

const irA = (ruta) => {
  router.push(ruta);
};

const iniciarEntrenamiento = () => {
  router.push('/deportista/entrenamiento');
};

const cerrarSesion = () => {
  authStore.logout();
  router.push('/login');
};

const mensajeError = (error, alternativa) => error.response?.data?.error || alternativa;

const cargarLimitaciones = async () => {
  cargandoLimitaciones.value = true;
  errorLimitaciones.value = '';
  try {
    const [catalogo, propias] = await Promise.all([
      api.get('/api/limitaciones'),
      api.get('/api/deportistas/me/limitaciones'),
    ]);
    catalogoLimitaciones.value = catalogo.data;
    const ids = new Set(propias.data.map((item) => item.idLimitacion));
    limitacionesOriginales.value = ids;
    limitacionesSeleccionadas.value = new Set(ids);
  } catch (error) {
    errorLimitaciones.value = mensajeError(error, 'No fue posible cargar las limitaciones.');
  } finally {
    cargandoLimitaciones.value = false;
  }
};

const alternarLimitacion = (idLimitacion) => {
  const nuevas = new Set(limitacionesSeleccionadas.value);
  if (nuevas.has(idLimitacion)) nuevas.delete(idLimitacion);
  else nuevas.add(idLimitacion);
  limitacionesSeleccionadas.value = nuevas;
};

const guardarLimitaciones = async () => {
  cargandoLimitaciones.value = true;
  mensajeLimitaciones.value = '';
  errorLimitaciones.value = '';
  try {
    const agregar = [...limitacionesSeleccionadas.value]
      .filter((id) => !limitacionesOriginales.value.has(id));
    const quitar = [...limitacionesOriginales.value]
      .filter((id) => !limitacionesSeleccionadas.value.has(id));
    await Promise.all([
      ...agregar.map((id) => api.post(`/api/deportistas/me/limitaciones/${id}`)),
      ...quitar.map((id) => api.delete(`/api/deportistas/me/limitaciones/${id}`)),
    ]);
    limitacionesOriginales.value = new Set(limitacionesSeleccionadas.value);
    mensajeLimitaciones.value = 'Limitaciones guardadas correctamente.';
  } catch (error) {
    errorLimitaciones.value = mensajeError(error, 'No fue posible guardar las limitaciones.');
    await cargarLimitaciones();
  } finally {
    cargandoLimitaciones.value = false;
  }
};

const guardarValoracion = async () => {
  guardandoValoracion.value = true;
  mensajeValoracion.value = '';
  errorValoracion.value = '';
  try {
    await api.post('/api/valoraciones', {
      rutinaId: Number(valoracion.rutinaId),
      puntuacion: Number(valoracion.puntuacion),
      comentario: valoracion.comentario,
    });
    valoracion.rutinaId = null;
    valoracion.puntuacion = 5;
    valoracion.comentario = '';
    mensajeValoracion.value = 'Valoración guardada correctamente.';
  } catch (error) {
    errorValoracion.value = mensajeError(error, 'No fue posible guardar la valoración.');
  } finally {
    guardandoValoracion.value = false;
  }
};

const cargarRutinasRecientes = async () => {
  cargandoRutinas.value = true;
  errorValoracion.value = '';
  try {
    const response = await api.get('/api/deportistas/me/rutinas-recientes');
    rutinasRecientes.value = response.data;
  } catch (error) {
    errorValoracion.value = mensajeError(error, 'No fue posible cargar las rutinas disponibles.');
  } finally {
    cargandoRutinas.value = false;
  }
};

onMounted(() => Promise.all([cargarLimitaciones(), cargarRutinasRecientes()]));
</script>

<template>
  <div class="home-wrapper">

    <!-- Navbar -->
    <nav class="navbar navbar-expand-lg navbar-dark bg-navbar-blue shadow-sm">
      <div class="container">

        <!-- Logo y título -->
        <span class="navbar-brand fw-bold" style="cursor: default;">
          <i class="bi bi-person-arms-up fs-4"></i>
          SGBRS
        </span>

        <!-- Perfil y cerrar Sesión -->
        <div class="collapse navbar-collapse" id="navbarMenu">
          <ul class="navbar-nav me-auto mb-2 mb-lg-0 ms-lg-4 gap-2">
            <li class="nav-item" v-for="seccion in secciones" :key="seccion.id">
              <a class="nav-link fw-semibold d-flex align-items-center gap-1 px-3 rounded-5 custom-nav-link" href="#" @click.prevent="irA(seccion.ruta)">
                <i class="bi" :class="seccion.icon"></i>
                {{ seccion.label }}
              </a>
            </li>
          </ul>

          <button class="btn btn-outline-light"
                  type="button"
                  @click="cerrarSesion">
            <i class="bi bi-box-arrow-right me-1"></i>
            <span>Cerrar sesión</span>
          </button>
        </div>

      </div>
    </nav>

    <!-- Contenido Principal -->
    <main class="container py-5">

      <div class="mb-4 title-section">
        <h2 class="fw-bold mb-1">¡Hola!</h2>
        <p class="text-muted mb-0">Aquí tienes un resumen de tu actividad para hoy.</p>
      </div>

      <div class="row g-4">

        <!-- Fila 1: Entrenamiento y Racha -->
        <div class="col-lg-8">
          <div class="card custom-card h-100">
            <div class="card-header card-header-custom py-3">
              <h5 class="mb-0 fw-bold text-dark">
                <i class="bi bi-lightning-charge-fill text-blue-main me-2"></i>
                Próxima Sesión
              </h5>
            </div>
            <!-- Cuerpo de la tarjeta -->
            <div class="card-body bg-status-card rounded-bottom-4 d-flex flex-column flex-md-row align-items-center justify-content-between p-4 gap-3">
              <div class="d-flex align-items-center gap-3">
                <span class="status-dot"></span>
                <div>
                  <h4 class="mb-0 fw-bold text-white">¿Listo para entrenar?</h4>
                  <p class="mb-0 text-white-50">¡Empieza a ejercitarte!</p>
                </div>
              </div>
              <button class="btn btn-light text-primary fw-bold px-4 py-3 shadow-sm w-100 w-md-auto" @click="iniciarEntrenamiento">
                Iniciar entrenamiento
              </button>
            </div>
          </div>
        </div>

        <div class="col-lg-4">
          <div class="card custom-card h-100">
            <div class="card-header card-header-custom py-3 text-center">
              <h5 class="mb-0 fw-bold text-dark">
                <i class="bi bi-award-fill text-blue-main me-2"></i>
                Racha
              </h5>
            </div>
            <!-- Cuerpo para la racha -->
            <div class="card-body bg-racha-dark rounded-bottom-4 d-flex flex-column align-items-center justify-content-center p-4">
              <i class="bi bi-fire text-warning mb-2" style="font-size: 3rem; line-height: 1;"></i>
              <h1 class="fw-bold text-white mb-0 display-4">{{ racha }}</h1>
              <span class="text-white-50 fs-5">días de racha</span>
            </div>
          </div>
        </div>

        <!-- Fila 2: Plan y minuta-->
        <div class="col-md-6">
          <div class="card custom-card summary-card h-100" @click="irA('/deportista/plan')">
            <div class="card-body p-4 d-flex align-items-center gap-4">
              <div class="icon-circle bg-blue-subtle text-blue-main d-flex align-items-center justify-content-center shadow-sm">
                <i class="bi bi-clipboard2-pulse fs-2"></i>
              </div>
              <div>
                <h4 class="fw-bold text-dark mb-1">Plan de entrenamiento</h4>
                <p class="text-muted mb-0">Revisa tu rutina de ejercicios</p>
              </div>
            </div>
          </div>
        </div>

        <div class="col-md-6">
          <div class="card custom-card summary-card h-100" @click="irA('/deportista/minuta')">
            <div class="card-body p-4 d-flex align-items-center gap-4">
              <div class="icon-circle bg-blue-subtle text-blue-main d-flex align-items-center justify-content-center shadow-sm">
                <i class="bi bi-heart-pulse-fill fs-2"></i>
              </div>
              <div>
                <h4 class="fw-bold text-dark mb-1">Minuta</h4>
                <p class="text-muted mb-0">Consulta tu plan de alimentación</p>
              </div>
            </div>
          </div>
        </div>

        <div class="col-lg-6">
          <section class="card custom-card h-100">
            <div class="card-header card-header-custom py-3">
              <h3 class="h5 mb-0 fw-bold">Mis limitaciones</h3>
            </div>
            <div class="card-body p-4">
              <div v-if="errorLimitaciones" class="alert alert-danger">{{ errorLimitaciones }}</div>
              <div v-if="mensajeLimitaciones" class="alert alert-success">{{ mensajeLimitaciones }}</div>
              <p v-if="cargandoLimitaciones && !catalogoLimitaciones.length" class="text-muted">Cargando catálogo…</p>
              <div v-else class="vstack gap-2 mb-3">
                <label v-for="limitacion in catalogoLimitaciones" :key="limitacion.idLimitacion"
                  class="form-check border rounded p-3 ps-5">
                  <input class="form-check-input" type="checkbox"
                    :checked="limitacionesSeleccionadas.has(limitacion.idLimitacion)"
                    @change="alternarLimitacion(limitacion.idLimitacion)">
                  <span class="fw-semibold">{{ limitacion.descripcion }}</span>
                  <small class="d-block text-muted">{{ limitacion.tipo }} · {{ limitacion.severidad || 'Sin severidad' }}</small>
                </label>
              </div>
              <button class="btn btn-primary" type="button" :disabled="cargandoLimitaciones"
                @click="guardarLimitaciones">Guardar limitaciones</button>
            </div>
          </section>
        </div>

        <div class="col-lg-6">
          <section class="card custom-card h-100">
            <div class="card-header card-header-custom py-3">
              <h3 class="h5 mb-0 fw-bold">Valorar rutina</h3>
            </div>
            <form class="card-body p-4" @submit.prevent="guardarValoracion">
              <div v-if="errorValoracion" class="alert alert-danger">{{ errorValoracion }}</div>
              <div v-if="mensajeValoracion" class="alert alert-success">{{ mensajeValoracion }}</div>
              <p v-if="cargandoRutinas" class="text-muted">Cargando rutinas…</p>
              <div v-else-if="!rutinasRecientes.length" class="alert alert-info">
                Todavía no tienes rutinas disponibles para valorar.
              </div>
              <div v-else class="mb-3">
                <label for="rutinaId" class="form-label">Rutina</label>
                <select id="rutinaId" v-model.number="valoracion.rutinaId" class="form-select" required>
                  <option :value="null" disabled>Selecciona una rutina</option>
                  <option v-for="rutina in rutinasRecientes" :key="rutina.idRutina" :value="rutina.idRutina">
                    {{ rutina.dia || 'Sin día' }} - {{ rutina.tipo || 'Sin tipo' }}
                  </option>
                </select>
              </div>
              <div v-if="rutinasRecientes.length" class="mb-3">
                <label for="puntuacion" class="form-label">Puntuación</label>
                <select id="puntuacion" v-model.number="valoracion.puntuacion" class="form-select" required>
                  <option v-for="numero in 5" :key="numero" :value="numero">{{ numero }}</option>
                </select>
              </div>
              <div v-if="rutinasRecientes.length" class="mb-3">
                <label for="comentario" class="form-label">Comentario</label>
                <textarea id="comentario" v-model.trim="valoracion.comentario" class="form-control"
                  rows="3" required></textarea>
              </div>
              <button v-if="rutinasRecientes.length" class="btn btn-primary" type="submit"
                :disabled="guardandoValoracion">
                Guardar valoración
              </button>
            </form>
          </section>
        </div>

      </div>
    </main>
  </div>
</template>

<style scoped>
/* --- FONDO DE LA PÁGINA --- */
.home-wrapper {
  min-height: 100vh;
  background-color: #f8f9fa;
}

/* --- ¡HOLA! --- */
.title-section h2 {
  color: #2f4b7e;
}

/* --- RAYO --- */
.text-blue-main {
  color: #385ea3;
}

/* --- NAVBAR SUPERIOR --- */
.bg-navbar-blue {
  background: linear-gradient(135deg, #577dc2, #385ea3);
}

.custom-nav-link {
  color: rgba(255, 255, 255, 0.8)s;
  transition: all 0.2s ease;
}

.custom-nav-link:hover {
  color: white;
  background-color: rgba(255, 255, 255, 0.1);
}

/* --- TARJETAS GLOBALES --- */
.custom-card {
  border-radius: 1rem;
  box-shadow: 0 4px 16px rgba(47, 75, 126, 0.08);
  border: none;
}

.card-header-custom {
  border-top-left-radius: 1rem;
  border-top-right-radius: 1rem ;
  background-color: white;
  border-bottom: 1px solid rgba(0, 0, 0, 0.05);
}

/* --- ESTILOS ESPECÍFICOS DE LAS TARJETAS --- */
.bg-status-card {
  background: linear-gradient(135deg, #577dc2, #385ea3);
}

.status-dot {
  width: 14px;
  height: 14px;
  min-width: 14px;
  border-radius: 50%;
  background-color: #f60707;
}

.bg-racha-dark {
  background: linear-gradient(135deg, #577dc2, #385ea3);
}

.text-primary {
  color: #385ea3;
}

/* --- TARJETAS DE BOTONES (RUTINA / MINUTA) --- */
.summary-card {
  cursor: pointer;
}

.summary-card:hover {
  transform: translateY(-3px);
}

.icon-circle {
  width: 65px;
  height: 65px;
  border-radius: 50%;
}

.bg-blue-subtle {
  background-color: #eef2fb;
}
</style>
