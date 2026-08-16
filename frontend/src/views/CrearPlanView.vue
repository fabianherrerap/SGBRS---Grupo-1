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
  <main class="crear-plan-container">
    <h1>Crear plan deportivo semanal</h1>

    <p v-if="store.loading && !store.preparacionData">Cargando datos del deportista...</p>
    <p v-else-if="store.error && !store.preparacionData" class="mensaje error">{{ store.error }}</p>

    <template v-else-if="store.preparacionData">
      <section class="info-section">
        <h2>{{ store.preparacionData.infoDeportista.nombre }}</h2>
        <p>Nivel físico: {{ store.preparacionData.infoDeportista.nivelFisico }}</p>
        <p>Catálogo disponible: {{ catalogo.length }} ejercicios</p>
      </section>

      <p v-if="mensajeValidacion" class="mensaje error">{{ mensajeValidacion }}</p>

      <form @submit.prevent="submitPlan">
        <section
          v-for="(rutina, index) in rutinas"
          :key="`${rutina.tipo}-${index}`"
          class="rutina-card"
        >
          <header class="rutina-header">
            <div>
              <h3>{{ rutina.titulo }}</h3>
              <p v-if="rutina.tipo === 'INTENSIDAD BAJA'" class="ayuda">
                Catálogo limitado a actividades de movilidad, meditación o estiramiento.
              </p>
            </div>
            <strong v-if="rutina.tipo === 'OCUPADO'" :class="{ limite: duracionRutina(rutina) > 1800 }">
              {{ formatearDuracion(duracionRutina(rutina)) }} / 30 min
            </strong>
          </header>

          <div v-if="catalogoRutina(rutina).length" class="catalogo">
            <label
              v-for="ejercicio in catalogoRutina(rutina)"
              :key="ejercicio.idEjercicio"
              class="ejercicio-opcion"
              :class="{ deshabilitado: opcionDeshabilitada(rutina, ejercicio) }"
            >
              <input
                v-model="rutina.ejercicios"
                type="checkbox"
                :value="ejercicio"
                :disabled="opcionDeshabilitada(rutina, ejercicio)"
                @change="mostrarRevision = false"
              >
              <span>
                {{ ejercicio.nombre }}
                <small>{{ ejercicio.tipo }} · {{ formatearDuracion(duracionEjercicio(ejercicio)) }}</small>
              </span>
            </label>
          </div>
          <p v-else class="mensaje advertencia">No hay ejercicios compatibles disponibles para esta rutina.</p>

          <div class="seleccionados">
            <h4>Ejercicios seleccionados ({{ rutina.ejercicios.length }})</h4>
            <p v-if="!rutina.ejercicios.length" class="ayuda">Todavía no seleccionas ejercicios.</p>
            <ul v-else>
              <li v-for="ejercicio in rutina.ejercicios" :key="ejercicio.idEjercicio">
                <span>{{ ejercicio.nombre }}</span>
                <button type="button" class="quitar" @click="quitarEjercicio(rutina, ejercicio.idEjercicio)">
                  Quitar
                </button>
              </li>
            </ul>
          </div>
        </section>

        <button v-if="!mostrarRevision" type="button" class="principal" @click="prepararRevision">
          Revisar plan
        </button>

        <section v-else class="revision">
          <h2>Revisión final</h2>
          <ul>
            <li v-for="(rutina, index) in rutinas" :key="`revision-${index}`">
              <strong>{{ rutina.titulo }}:</strong>
              {{ rutina.ejercicios.map((ejercicio) => ejercicio.nombre).join(', ') }}
              <span v-if="rutina.tipo === 'OCUPADO'">({{ formatearDuracion(duracionRutina(rutina)) }})</span>
            </li>
          </ul>
          <div class="acciones">
            <button type="button" class="secundario" @click="mostrarRevision = false">Seguir editando</button>
            <button type="submit" class="principal" :disabled="store.loading">
              {{ store.loading ? 'Creando plan...' : 'Crear plan' }}
            </button>
          </div>
        </section>
      </form>
    </template>
  </main>
</template>

<style scoped>
.crear-plan-container { max-width: 1050px; margin: 0 auto; padding: 24px; font-family: sans-serif; color: #24302a; }
.info-section, .revision { background: #f2f7f4; padding: 18px; border-radius: 10px; margin-bottom: 20px; }
.info-section h2, .rutina-card h3, .seleccionados h4 { margin-top: 0; }
.rutina-card { border: 1px solid #ccd8d0; padding: 18px; margin-bottom: 18px; border-radius: 10px; }
.rutina-header { display: flex; justify-content: space-between; gap: 16px; align-items: flex-start; }
.catalogo { display: grid; grid-template-columns: repeat(auto-fit, minmax(240px, 1fr)); gap: 8px; margin: 14px 0; }
.ejercicio-opcion { display: flex; gap: 9px; padding: 10px; border: 1px solid #d9e1dc; border-radius: 7px; cursor: pointer; }
.ejercicio-opcion small { display: block; color: #65736b; margin-top: 3px; }
.deshabilitado { opacity: 0.5; cursor: not-allowed; }
.seleccionados { margin-top: 16px; }
.seleccionados ul, .revision ul { padding-left: 20px; }
.seleccionados li { display: flex; justify-content: space-between; align-items: center; margin-bottom: 6px; }
.ayuda { color: #65736b; margin: 4px 0; }
.mensaje { padding: 10px 12px; border-radius: 6px; }
.error { color: #9d1c1c; background: #fff0f0; }
.advertencia { color: #805b00; background: #fff8df; }
.limite { color: #b42318; }
button { border: 0; border-radius: 6px; padding: 10px 16px; cursor: pointer; }
button:disabled { opacity: 0.55; cursor: not-allowed; }
.principal { background: #2f855a; color: white; }
.secundario { background: #dfe8e2; color: #24302a; }
.quitar { background: transparent; color: #a32020; padding: 4px 8px; }
.acciones { display: flex; gap: 10px; justify-content: flex-end; }
@media (max-width: 640px) { .rutina-header { flex-direction: column; } }
</style>
