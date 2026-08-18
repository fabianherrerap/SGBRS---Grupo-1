<script setup>
import { computed, onMounted, ref } from 'vue';
import { useRoute, useRouter } from 'vue-router';
import { usePlanDeportivoStore } from '../stores/planDeportivoStore';

const route = useRoute();
const router = useRouter();
const store = usePlanDeportivoStore();
const deportistaId = Number(route.params.id);
const mensajeValidacion = ref('');
const paso = ref(1);
const diaActualIndex = ref(0);
const diasDescanso = ref([]);
const rutinas = ref([]);

const diasSemana = [
  { valor: 'LUNES', etiqueta: 'Lunes' }, { valor: 'MARTES', etiqueta: 'Martes' },
  { valor: 'MIERCOLES', etiqueta: 'Miércoles' }, { valor: 'JUEVES', etiqueta: 'Jueves' },
  { valor: 'VIERNES', etiqueta: 'Viernes' }, { valor: 'SABADO', etiqueta: 'Sábado' },
  { valor: 'DOMINGO', etiqueta: 'Domingo' },
];
const variantesDia = [
  { tipo: 'NORMAL', titulo: 'Rutina NORMAL' },
  { tipo: 'INTENSIDAD BAJA', titulo: 'Rutina INTENSIDAD BAJA' },
  { tipo: 'OCUPADO', titulo: 'Rutina OCUPADO 1' },
  { tipo: 'OCUPADO', titulo: 'Rutina OCUPADO 2' },
  { tipo: 'OCUPADO', titulo: 'Rutina OCUPADO 3' },
];

const catalogo = computed(() => store.preparacionData?.ejerciciosFiltrados ?? []);
const infoDeportista = computed(() => store.preparacionData?.infoDeportista ?? {});
const historialPlanes = computed(() => store.preparacionData?.historialPlanes ?? []);
const valoracionesRecientes = computed(() => store.preparacionData?.valoracionesRecientes ?? []);
const limitaciones = computed(() => infoDeportista.value.limitaciones ?? []);
const nombreCompleto = computed(() => {
  if (infoDeportista.value.nombre) return infoDeportista.value.nombre;
  const nombre = [infoDeportista.value.nombreUsuario, infoDeportista.value.apellidoUsuario]
    .filter(Boolean).join(' ');
  return nombre || 'Sin nombre registrado';
});
const mostrarDato = (valor, alternativa = 'Sin información') =>
  valor === null || valor === undefined || valor === '' ? alternativa : valor;
const mostrarMedida = (valor, unidad) => Number(valor) > 0 ? `${valor} ${unidad}` : 'Sin información';
const diasEntrenamiento = computed(() => diasSemana.filter((dia) => !diasDescanso.value.includes(dia.valor)));
const diaActual = computed(() => diasEntrenamiento.value[diaActualIndex.value]);
const rutinasDia = computed(() => diaActual.value
  ? rutinas.value.filter((rutina) => rutina.dia === diaActual.value.valor) : []);

const crearRutinasDia = (dia) => variantesDia.map((variante) => ({ ...variante, dia, ejercicios: [] }));
const descansoDeshabilitado = (dia) => diasDescanso.value.length >= 2 && !diasDescanso.value.includes(dia);
const esBajaIntensidad = (ejercicio) => {
  const tipo = ejercicio?.tipo?.trim().toUpperCase();
  return ['MOVILIDAD', 'MEDITACION', 'ESTIRAMIENTO'].includes(tipo);
};
const catalogoRutina = (rutina) => rutina.tipo === 'INTENSIDAD BAJA'
  ? catalogo.value.filter(esBajaIntensidad) : catalogo.value;
const duracionEjercicio = (ejercicio) => (ejercicio.duracionMinutos ?? 0) * 60 + (ejercicio.duracionSegundos ?? 0);
const duracionRutina = (rutina) => rutina.ejercicios.reduce(
  (total, ejercicio) => total + duracionEjercicio(ejercicio), 0,
);
const formatearDuracion = (segundos) => {
  const minutos = Math.floor(segundos / 60);
  return `${minutos} min ${(segundos % 60).toString().padStart(2, '0')} s`;
};
const estaSeleccionado = (rutina, ejercicio) => rutina.ejercicios.some(
  (seleccionado) => seleccionado.idEjercicio === ejercicio.idEjercicio,
);
const opcionDeshabilitada = (rutina, ejercicio) => rutina.tipo === 'OCUPADO'
  && !estaSeleccionado(rutina, ejercicio)
  && duracionRutina(rutina) + duracionEjercicio(ejercicio) > 1800;
const quitarEjercicio = (rutina, ejercicioId) => {
  rutina.ejercicios = rutina.ejercicios.filter((ejercicio) => ejercicio.idEjercicio !== ejercicioId);
};

const validarRutinas = (rutinasAValidar) => {
  if (rutinasAValidar.length !== 5) return 'Cada día de entrenamiento debe contener cinco rutinas.';
  if (rutinasAValidar.some((rutina) => rutina.ejercicios.length === 0)) {
    return 'Cada rutina debe contener al menos un ejercicio.';
  }
  const baja = rutinasAValidar.find((rutina) => rutina.tipo === 'INTENSIDAD BAJA');
  if (!baja?.ejercicios.every(esBajaIntensidad)) {
    return 'La rutina de intensidad baja sólo admite ejercicios de movilidad, meditación o estiramiento.';
  }
  if (rutinasAValidar.some((rutina) => rutina.tipo === 'OCUPADO' && duracionRutina(rutina) > 1800)) {
    return 'Cada rutina OCUPADO debe durar como máximo 30 minutos.';
  }
  return '';
};

const continuarACreacion = () => {
  if (catalogo.value.length === 0) {
    mensajeValidacion.value = 'No hay ejercicios disponibles. Reinicia el backend para cargar el catálogo base.';
    return;
  }
  if (!catalogo.value.some(esBajaIntensidad)) {
    mensajeValidacion.value = 'Faltan ejercicios de movilidad o estiramiento para crear la rutina de intensidad baja.';
    return;
  }
  if (diasDescanso.value.length !== 2) {
    mensajeValidacion.value = 'Debes seleccionar exactamente dos días de descanso.';
    return;
  }
  rutinas.value = diasEntrenamiento.value.flatMap((dia) => crearRutinasDia(dia.valor));
  diaActualIndex.value = 0;
  mensajeValidacion.value = '';
  paso.value = 2;
};
const guardarDiaYContinuar = () => {
  mensajeValidacion.value = validarRutinas(rutinasDia.value);
  if (mensajeValidacion.value) return;
  if (diaActualIndex.value === diasEntrenamiento.value.length - 1) paso.value = 3;
  else diaActualIndex.value += 1;
};
const diaAnterior = () => {
  if (diaActualIndex.value > 0) {
    diaActualIndex.value -= 1;
    mensajeValidacion.value = '';
  }
};
const volverAEditar = () => {
  paso.value = 2;
  diaActualIndex.value = diasEntrenamiento.value.length - 1;
  mensajeValidacion.value = '';
};
const validarPlan = () => {
  if (diasDescanso.value.length !== 2) return 'El plan debe tener exactamente dos días de descanso.';
  if (rutinas.value.length !== 25) return 'El plan debe contener exactamente 25 rutinas.';
  for (const dia of diasEntrenamiento.value) {
    const error = validarRutinas(rutinas.value.filter((rutina) => rutina.dia === dia.valor));
    if (error) return `${dia.etiqueta}: ${error}`;
  }
  return '';
};

const ejercicioParaPayload = (ejercicio) => ({
  idEjercicio: ejercicio.idEjercicio, nombre: ejercicio.nombre, descripcion: ejercicio.descripcion,
  tipo: ejercicio.tipo, lesion: ejercicio.lesion, series: ejercicio.series,
  repeticiones: ejercicio.repeticiones, duracionMinutos: ejercicio.duracionMinutos,
  duracionSegundos: ejercicio.duracionSegundos, equipoNecesario: ejercicio.equipoNecesario,
});
const construirPayload = () => ({
  deportistaId, entrenadorId: 1, estado: 'VALIDO', diasDescanso: diasDescanso.value,
  rutinas: {
    duracionEstimada: 0,
    rutinas: rutinas.value.map((rutina) => ({
      dia: rutina.dia, tipo: rutina.tipo,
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
    <div v-if="store.loading && !store.preparacionData" class="alert alert-info">Cargando datos del deportista...</div>
    <div v-else-if="store.error && !store.preparacionData" class="alert alert-danger">{{ store.error }}</div>

    <template v-else-if="store.preparacionData">
      <section v-if="paso === 1" class="mb-4">
        <div class="card shadow-sm mb-3">
          <div class="card-header"><h2 class="h4 mb-0">Información del deportista</h2></div>
          <div class="card-body">
            <h3 class="h5 mb-3">{{ nombreCompleto }}</h3>
            <div class="row g-3">
              <div class="col-6 col-md-3"><strong class="d-block">Edad</strong>{{ mostrarMedida(infoDeportista.edad, 'años') }}</div>
              <div class="col-6 col-md-3"><strong class="d-block">Nivel físico</strong>{{ mostrarDato(infoDeportista.nivelFisico) }}</div>
              <div class="col-6 col-md-3"><strong class="d-block">Peso</strong>{{ mostrarMedida(infoDeportista.pesoKg, 'kg') }}</div>
              <div class="col-6 col-md-3"><strong class="d-block">Altura</strong>{{ mostrarMedida(infoDeportista.altura, 'm') }}</div>
              <div class="col-6 col-md-3"><strong class="d-block">Racha actual</strong>{{ mostrarDato(infoDeportista.rachaActual, '0') }} días</div>
              <div class="col-12 col-md-9">
                <strong class="d-block">Lesión</strong>
                <span v-if="infoDeportista.lesion">
                  {{ mostrarDato(infoDeportista.lesion.descripcion, 'Lesión sin descripción') }}
                  <span v-if="infoDeportista.lesion.severidad" class="badge text-bg-warning ms-1">
                    {{ infoDeportista.lesion.severidad }}
                  </span>
                </span>
                <span v-else>Sin lesión</span>
              </div>
              <div class="col-12">


                <strong class="d-block mb-1">Limitaciones</strong>
                <span v-if="!limitaciones.length">Sin limitaciones</span>
                <span v-else class="d-flex flex-wrap gap-2">
                  <span v-for="limitacion in limitaciones" :key="limitacion.idLimitacion" class="badge text-bg-secondary">
                    {{ mostrarDato(limitacion.descripcion, mostrarDato(limitacion.tipo)) }}
                  </span>
                </span>
              </div>
            </div>
          </div>
        </div>

        <div class="col-12">
          <strong class="d-block mb-1">Meta personal</strong>

          <div v-if="infoDeportista.metaPersonal">
    <span>
      {{ infoDeportista.metaPersonal.tipoMeta || 'Meta sin descripción' }}
    </span>

            <span v-if="infoDeportista.metaPersonal.pesoIdeal">
      · Peso ideal: {{ infoDeportista.metaPersonal.pesoIdeal }} kg
    </span>

            <span v-if="infoDeportista.metaPersonal.porcentajeGrasaObjetivo != null">
      · Grasa objetivo:
      {{ infoDeportista.metaPersonal.porcentajeGrasaObjetivo }}%
    </span>

            <span v-if="infoDeportista.metaPersonal.estadoMeta">
      · Estado: {{ infoDeportista.metaPersonal.estadoMeta }}
    </span>
          </div>

          <span v-else class="text-muted">
    Sin meta personal registrada.
  </span>
        </div>





        <div class="row g-3">
          <div class="col-12 col-lg-4">
            <div class="card h-100 border-primary-subtle">
              <div class="card-body">
                <h3 class="h5 card-title">Catálogo</h3>
                <p class="display-6 mb-0">{{ catalogo.length }}</p>
                <p class="text-body-secondary mb-0">ejercicios disponibles</p>
              </div>
            </div>
          </div>
          <div class="col-12 col-lg-4">
            <div class="card h-100">
              <div class="card-header"><h3 class="h5 mb-0">Historial de planes</h3></div>
              <div class="card-body p-0">
                <p v-if="!historialPlanes.length" class="text-body-secondary p-3 mb-0">Sin planes anteriores</p>
                <ul v-else class="list-group list-group-flush">
                  <li v-for="plan in historialPlanes" :key="plan.id" class="list-group-item d-flex justify-content-between gap-2">
                    <span>Plan #{{ mostrarDato(plan.id, '—') }}</span>
                    <span class="badge text-bg-light">{{ mostrarDato(plan.estado) }}</span>
                  </li>
                </ul>
              </div>
            </div>
          </div>
          <div class="col-12 col-lg-4">
            <div class="card h-100">
              <div class="card-header"><h3 class="h5 mb-0">Valoraciones recientes</h3></div>
              <div class="card-body p-0">
                <p v-if="!valoracionesRecientes.length" class="text-body-secondary p-3 mb-0">Sin valoraciones recientes</p>
                <ul v-else class="list-group list-group-flush">
                  <li v-for="valoracion in valoracionesRecientes" :key="valoracion.idValoracion" class="list-group-item">
                    <div class="d-flex justify-content-between gap-2 mb-1">
                      <span class="badge text-bg-primary">Puntuación {{ mostrarDato(valoracion.puntuacion, '—') }}</span>
                      <small class="text-body-secondary">{{ mostrarDato(valoracion.fecha, 'Sin fecha') }}</small>
                    </div>
                    <small>{{ mostrarDato(valoracion.comentario, 'Sin comentario') }}</small>
                  </li>
                </ul>
              </div>
            </div>
          </div>
        </div>
      </section>
      <div v-if="mensajeValidacion" class="alert alert-danger">{{ mensajeValidacion }}</div>

      <section v-if="paso === 1" class="card shadow-sm">
        <div class="card-header"><h2 class="h4 mb-0">1. Seleccionar días de descanso</h2></div>
        <div class="card-body">
          <p>Selecciona exactamente dos días. Los otros cinco serán días de entrenamiento.</p>
          <p class="fw-semibold">Días de descanso seleccionados: {{ diasDescanso.length }} / 2</p>
          <div class="row g-2 mb-4">
            <div v-for="dia in diasSemana" :key="dia.valor" class="col-6 col-md-4 col-lg">
              <label class="form-check border rounded p-3 ps-5 h-100">
                <input v-model="diasDescanso" class="form-check-input" type="checkbox" :value="dia.valor"
                  :disabled="descansoDeshabilitado(dia.valor)" @change="mensajeValidacion = ''">
                <span class="form-check-label">{{ dia.etiqueta }}</span>
              </label>
            </div>
          </div>
          <div class="d-flex justify-content-end"><button type="button" class="btn btn-primary" @click="continuarACreacion">
            Continuar a creación del plan
          </button></div>
        </div>
      </section>

      <template v-else>
        <nav class="nav nav-pills flex-wrap gap-2 mb-4" aria-label="Estado de la semana">
          <span v-for="dia in diasSemana" :key="dia.valor" class="nav-link border"
            :class="{ active: paso === 2 && diaActual?.valor === dia.valor, 'text-body-secondary': diasDescanso.includes(dia.valor) }">
            {{ dia.etiqueta }}
            <span v-if="diasDescanso.includes(dia.valor)" class="badge text-bg-secondary ms-1">Descanso</span>
            <span v-else-if="paso === 3 || diasEntrenamiento.findIndex((item) => item.valor === dia.valor) < diaActualIndex" class="ms-1">✓</span>
          </span>
        </nav>

        <form v-if="paso === 2" @submit.prevent="guardarDiaYContinuar">
          <h2 class="h3 mb-3">Día actual: {{ diaActual.etiqueta.toUpperCase() }}</h2>
          <section v-for="(rutina, index) in rutinasDia" :key="`${rutina.dia}-${rutina.tipo}-${index}`" class="card shadow-sm mb-4">
            <header class="card-header d-flex flex-column flex-md-row justify-content-between gap-2 py-3">
              <div><h3 class="h5 mb-1">{{ rutina.titulo }}</h3>
                <p v-if="rutina.tipo === 'INTENSIDAD BAJA'" class="text-body-secondary small mb-0">
                  Catálogo limitado a movilidad, meditación o estiramiento.
                </p></div>
              <span v-if="rutina.tipo === 'OCUPADO'" class="badge text-bg-primary align-self-start">
                {{ formatearDuracion(duracionRutina(rutina)) }} / 30 min
              </span>
            </header>
            <div class="card-body">
              <div v-if="catalogoRutina(rutina).length" class="row g-2 mb-4">
                <div v-for="ejercicio in catalogoRutina(rutina)" :key="ejercicio.idEjercicio" class="col-12 col-md-6 col-xl-4">
                  <label class="form-check border rounded p-3 ps-5 h-100" :class="{ 'opacity-50': opcionDeshabilitada(rutina, ejercicio) }">
                    <input v-model="rutina.ejercicios" class="form-check-input" type="checkbox" :value="ejercicio"
                      :disabled="opcionDeshabilitada(rutina, ejercicio)" @change="mensajeValidacion = ''">
                    <span class="form-check-label fw-semibold">{{ ejercicio.nombre }}</span>
                    <small class="d-block text-body-secondary mt-1">
                      {{ ejercicio.tipo }} · {{ formatearDuracion(duracionEjercicio(ejercicio)) }}
                    </small>
                  </label>
                </div>
              </div>
              <div v-else class="alert alert-warning">No hay ejercicios compatibles para esta rutina.</div>
              <h4 class="h6">Ejercicios seleccionados ({{ rutina.ejercicios.length }})</h4>
              <p v-if="!rutina.ejercicios.length" class="text-body-secondary mb-0">Todavía no seleccionas ejercicios.</p>
              <ul v-else class="list-group">
                <li v-for="ejercicio in rutina.ejercicios" :key="ejercicio.idEjercicio"
                  class="list-group-item d-flex justify-content-between align-items-center gap-3">
                  <span>{{ ejercicio.nombre }}</span>
                  <button type="button" class="btn btn-sm btn-outline-danger"
                    @click="quitarEjercicio(rutina, ejercicio.idEjercicio)">Quitar</button>
                </li>
              </ul>
            </div>
          </section>
          <div class="d-flex justify-content-between gap-2">
            <button type="button" class="btn btn-outline-secondary" :disabled="diaActualIndex === 0" @click="diaAnterior">Día anterior</button>
            <button type="submit" class="btn btn-primary">
              {{ diaActualIndex === diasEntrenamiento.length - 1 ? 'Revisar plan semanal' : 'Guardar día y continuar' }}
            </button>
          </div>
        </form>

        <section v-else class="card border-primary">
          <div class="card-header bg-primary-subtle"><h2 class="h4 mb-0">3. Revisión del plan semanal</h2></div>
          <div class="card-body">
            <div v-for="dia in diasSemana" :key="`revision-${dia.valor}`" class="mb-4">
              <h3 class="h5">{{ dia.etiqueta.toUpperCase() }}</h3>
              <div v-if="diasDescanso.includes(dia.valor)" class="alert alert-secondary py-2">DESCANSO</div>
              <ul v-else class="list-group">
                <li v-for="rutina in rutinas.filter((item) => item.dia === dia.valor)"
                  :key="`${dia.valor}-${rutina.titulo}`" class="list-group-item">
                  <strong>{{ rutina.titulo }}:</strong> {{ rutina.ejercicios.length }} ejercicios
                  <span v-if="rutina.tipo === 'OCUPADO'"> - {{ formatearDuracion(duracionRutina(rutina)) }}</span>
                </li>
              </ul>
            </div>
            <div class="d-flex flex-column flex-sm-row justify-content-end gap-2">
              <button type="button" class="btn btn-outline-secondary" @click="volverAEditar">Volver a editar</button>
              <button type="button" class="btn btn-primary" :disabled="store.loading" @click="submitPlan">
                {{ store.loading ? 'Creando plan...' : 'Confirmar y crear plan' }}
              </button>
            </div>
          </div>
        </section>
      </template>
    </template>
  </main>
</template>
