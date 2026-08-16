<script setup>
import { computed, onMounted, ref } from 'vue';
import { useRoute, useRouter } from 'vue-router';
import { usePlanDeportivoStore } from '../stores/planDeportivoStore';

const route = useRoute();
const router = useRouter();
const store = usePlanDeportivoStore();
const deportistaId = Number(route.params.id);
const mensajeValidacion = ref('');
const mostrarRevision = ref(false);

const rutinas = ref([
  { tipo: 'NORMAL', titulo: 'Rutina NORMAL', ejercicios: [] },
  { tipo: 'INTENSIDAD BAJA', titulo: 'Rutina INTENSIDAD BAJA', ejercicios: [] },
  { tipo: 'OCUPADO', titulo: 'Rutina OCUPADO 1', ejercicios: [] },
  { tipo: 'OCUPADO', titulo: 'Rutina OCUPADO 2', ejercicios: [] },
  { tipo: 'OCUPADO', titulo: 'Rutina OCUPADO 3', ejercicios: [] },
]);

const catalogo = computed(() => store.preparacionData?.ejerciciosFiltrados ?? []);

const esBajaIntensidad = (ejercicio) => {
  const tipo = ejercicio?.tipo?.trim().toUpperCase();
  return ['MOVILIDAD', 'MEDITACION', 'ESTIRAMIENTO'].includes(tipo);
};

const catalogoRutina = (rutina) => {
  return rutina.tipo === 'INTENSIDAD BAJA'
    ? catalogo.value.filter(esBajaIntensidad)
    : catalogo.value;
};

const duracionEjercicio = (ejercicio) => {
  return (ejercicio.duracionMinutos ?? 0) * 60 + (ejercicio.duracionSegundos ?? 0);
};

const duracionRutina = (rutina) => {
  return rutina.ejercicios.reduce((total, ejercicio) => total + duracionEjercicio(ejercicio), 0);
};

const formatearDuracion = (segundos) => {
  const minutos = Math.floor(segundos / 60);
  const restoSegundos = segundos % 60;
  return `${minutos} min ${restoSegundos.toString().padStart(2, '0')} s`;
};

const estaSeleccionado = (rutina, ejercicio) => {
  return rutina.ejercicios.some((seleccionado) => seleccionado.idEjercicio === ejercicio.idEjercicio);
};

const opcionDeshabilitada = (rutina, ejercicio) => {
  return rutina.tipo === 'OCUPADO'
    && !estaSeleccionado(rutina, ejercicio)
    && duracionRutina(rutina) + duracionEjercicio(ejercicio) > 1800;
};

const quitarEjercicio = (rutina, ejercicioId) => {
  rutina.ejercicios = rutina.ejercicios.filter((ejercicio) => ejercicio.idEjercicio !== ejercicioId);
  mostrarRevision.value = false;
};

const validarPlan = () => {
  if (rutinas.value.length !== 5) {
    return 'El plan debe contener exactamente cinco rutinas.';
  }

  if (rutinas.value.some((rutina) => rutina.ejercicios.length === 0)) {
    return 'Cada rutina debe contener al menos un ejercicio.';
  }

  const baja = rutinas.value.find((rutina) => rutina.tipo === 'INTENSIDAD BAJA');
  if (!baja.ejercicios.every(esBajaIntensidad)) {
    return 'La rutina de intensidad baja sólo admite ejercicios de movilidad, meditación o estiramiento.';
  }

  if (rutinas.value.some((rutina) => rutina.tipo === 'OCUPADO' && duracionRutina(rutina) > 1800)) {
    return 'Cada rutina OCUPADO debe durar como máximo 30 minutos.';
  }

  return '';
};

const prepararRevision = () => {
  mensajeValidacion.value = validarPlan();
  mostrarRevision.value = !mensajeValidacion.value;
};

const ejercicioParaPayload = (ejercicio) => ({
  idEjercicio: ejercicio.idEjercicio,
  nombre: ejercicio.nombre,
  descripcion: ejercicio.descripcion,
  tipo: ejercicio.tipo,
  lesion: ejercicio.lesion,
  series: ejercicio.series,
  repeticiones: ejercicio.repeticiones,
  duracionMinutos: ejercicio.duracionMinutos,
  duracionSegundos: ejercicio.duracionSegundos,
  equipoNecesario: ejercicio.equipoNecesario,
});

const construirPayload = () => ({
  deportistaId,
  entrenadorId: 1,
  estado: 'VALIDO',
  rutinas: {
    duracionEstimada: 0,
    rutinas: rutinas.value.map((rutina) => ({
      tipo: rutina.tipo,
      ejercicios: rutina.ejercicios.map(ejercicioParaPayload),
    })),
  },
});

const submitPlan = async () => {
  mensajeValidacion.value = validarPlan();
  if (mensajeValidacion.value) return;

  try {
    const respuesta = await store.crearPlan(construirPayload());
    alert(respuesta.mensaje || 'Plan creado exitosamente');
    router.push('/');
  } catch (error) {
    mensajeValidacion.value = error.message;
  }
};

onMounted(() => store.fetchPreparacion(deportistaId));
</script>

<template>
  <main class="container py-4 py-lg-5">
    <h1 class="mb-4">Crear plan deportivo semanal</h1>

    <div v-if="store.loading && !store.preparacionData" class="alert alert-info" role="status">
      Cargando datos del deportista...
    </div>
    <div v-else-if="store.error && !store.preparacionData" class="alert alert-danger" role="alert">
      {{ store.error }}
    </div>

    <template v-else-if="store.preparacionData">
      <section class="card bg-body-tertiary border-0 mb-4">
        <div class="card-body">
          <h2 class="h4 card-title">{{ store.preparacionData.infoDeportista.nombre }}</h2>
          <p class="card-text mb-1">
            <strong>Nivel físico:</strong> {{ store.preparacionData.infoDeportista.nivelFisico }}
          </p>
          <p class="card-text mb-0">
            <strong>Catálogo disponible:</strong> {{ catalogo.length }} ejercicios
          </p>
        </div>
      </section>

      <div v-if="mensajeValidacion" class="alert alert-danger" role="alert">
        {{ mensajeValidacion }}
      </div>

      <form @submit.prevent="submitPlan">
        <section
          v-for="(rutina, index) in rutinas"
          :key="`${rutina.tipo}-${index}`"
          class="card shadow-sm mb-4"
        >
          <header class="card-header d-flex flex-column flex-md-row justify-content-between gap-2 py-3">
            <div>
              <h3 class="h5 mb-1">{{ rutina.titulo }}</h3>
              <p v-if="rutina.tipo === 'INTENSIDAD BAJA'" class="text-body-secondary small mb-0">
                Catálogo limitado a actividades de movilidad, meditación o estiramiento.
              </p>
            </div>
            <span
              v-if="rutina.tipo === 'OCUPADO'"
              class="badge align-self-start"
              :class="duracionRutina(rutina) > 1800 ? 'text-bg-danger' : 'text-bg-primary'"
            >
              {{ formatearDuracion(duracionRutina(rutina)) }} / 30 min
            </span>
          </header>

          <div class="card-body">
            <div v-if="catalogoRutina(rutina).length" class="row g-2 mb-4">
              <div
                v-for="ejercicio in catalogoRutina(rutina)"
                :key="ejercicio.idEjercicio"
                class="col-12 col-md-6 col-xl-4"
              >
                <label
                  class="form-check border rounded p-3 ps-5 h-100"
                  :class="{ 'opacity-50': opcionDeshabilitada(rutina, ejercicio) }"
                >
                  <input
                    v-model="rutina.ejercicios"
                    class="form-check-input"
                    type="checkbox"
                    :value="ejercicio"
                    :disabled="opcionDeshabilitada(rutina, ejercicio)"
                    @change="mostrarRevision = false"
                  >
                  <span class="form-check-label fw-semibold">{{ ejercicio.nombre }}</span>
                  <small class="d-block text-body-secondary mt-1">
                    {{ ejercicio.tipo }} · {{ formatearDuracion(duracionEjercicio(ejercicio)) }}
                  </small>
                </label>
              </div>
            </div>
            <div v-else class="alert alert-warning" role="alert">
              No hay ejercicios compatibles disponibles para esta rutina.
            </div>

            <div>
              <h4 class="h6">Ejercicios seleccionados ({{ rutina.ejercicios.length }})</h4>
              <p v-if="!rutina.ejercicios.length" class="text-body-secondary mb-0">
                Todavía no seleccionas ejercicios.
              </p>
              <ul v-else class="list-group">
                <li
                  v-for="ejercicio in rutina.ejercicios"
                  :key="ejercicio.idEjercicio"
                  class="list-group-item d-flex justify-content-between align-items-center gap-3"
                >
                  <span>{{ ejercicio.nombre }}</span>
                  <button
                    type="button"
                    class="btn btn-sm btn-outline-danger"
                    @click="quitarEjercicio(rutina, ejercicio.idEjercicio)"
                  >
                    Quitar
                  </button>
                </li>
              </ul>
            </div>
          </div>
        </section>

        <div v-if="!mostrarRevision" class="d-flex justify-content-end">
          <button type="button" class="btn btn-primary" @click="prepararRevision">
            Revisar plan
          </button>
        </div>

        <section v-else class="card border-primary">
          <div class="card-header bg-primary-subtle">
            <h2 class="h4 mb-0">Revisión final</h2>
          </div>
          <div class="card-body">
            <ul class="list-group list-group-flush mb-4">
              <li
                v-for="(rutina, index) in rutinas"
                :key="`revision-${index}`"
                class="list-group-item px-0"
              >
                <strong>{{ rutina.titulo }}:</strong>
                {{ rutina.ejercicios.map((ejercicio) => ejercicio.nombre).join(', ') }}
                <span v-if="rutina.tipo === 'OCUPADO'">
                  ({{ formatearDuracion(duracionRutina(rutina)) }})
                </span>
              </li>
            </ul>
            <div class="d-flex flex-column flex-sm-row gap-2 justify-content-end">
              <button type="button" class="btn btn-outline-secondary" @click="mostrarRevision = false">
                Seguir editando
              </button>
              <button type="submit" class="btn btn-primary" :disabled="store.loading">
                {{ store.loading ? 'Creando plan...' : 'Crear plan' }}
              </button>
            </div>
          </div>
        </section>
      </form>
    </template>
  </main>
</template>
