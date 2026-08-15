<script setup>
import { ref, onMounted } from 'vue';
import { useRoute, useRouter } from 'vue-router';
import { usePlanDeportivoStore } from '../stores/planDeportivoStore';

const route = useRoute();
const router = useRouter();
const store = usePlanDeportivoStore();

// Obtenemos el ID del deportista desde la URL
const deportistaId = route.params.id;

// Estructura reactiva que enviaremos al backend
const planForm = ref({
  deportistaId: Number(deportistaId),
  entrenadorId: 1, // Esto debería venir de la sesión del usuario actual
  estado: "VALIDO",
  rutinas: {
    duracionEstimada: 0,
    rutinas: [
      { tipo: "INTENSIDAD ALTA", ejercicios: [] },
      { tipo: "INTENSIDAD MEDIA", ejercicios: [] },
      { tipo: "INTENSIDAD BAJA", ejercicios: [] },
      { tipo: "OCUPADO", ejercicios: [] },
      { tipo: "LIBRE", ejercicios: [] }
    ]
  }
});

onMounted(() => {
  store.fetchPreparacion(deportistaId);
});

const submitPlan = async () => {
  try {
    await store.crearPlan(planForm.value);
    alert('¡Plan creado exitosamente!');
    router.push('/'); // Redirigir al inicio o panel
  } catch (error) {
    alert('Hubo un problema al crear el plan: ' + error.message);
  }
};
</script>

<template>
  <div class="crear-plan-container">
    <h1>Crear Plan Deportivo</h1>

    <div v-if="store.loading">Cargando datos del deportista...</div>
    <div v-else-if="store.error" class="error">{{ store.error }}</div>
    
    <div v-else-if="store.preparacionData">
      <!-- Sección de Información (Pantalla 1) -->
      <section class="info-section">
        <h3>Deportista: {{ store.preparacionData.infoDeportista.nombre }}</h3>
        <p>Nivel Físico: {{ store.preparacionData.infoDeportista.nivelFisico }}</p>
      </section>

      <!-- Formulario de Creación (Pantalla 2) -->
      <form @submit.prevent="submitPlan">
        <h3>Asignar Rutinas (5 Días)</h3>
        
        <div v-for="(rutina, index) in planForm.rutinas.rutinas" :key="index" class="rutina-card">
          <h4>Día {{ index + 1 }} - Tipo: {{ rutina.tipo }}</h4>
          
          <label>Selecciona un ejercicio (filtrados por lesión):</label>
          <select v-model="rutina.ejercicios[0]" required>
            <option disabled value="">Seleccione un ejercicio...</option>
            <option 
              v-for="ejercicio in store.preparacionData.ejerciciosFiltrados" 
              :key="ejercicio.idEjercicio" 
              :value="{ idEjercicio: ejercicio.idEjercicio }">
              {{ ejercicio.nombre }} ({{ ejercicio.tipo }})
            </option>
          </select>
        </div>

        <button type="submit" :disabled="store.loading">
          {{ store.loading ? 'Guardando...' : 'Guardar Plan Semanal' }}
        </button>
      </form>
    </div>
  </div>
</template>

<style scoped>
.crear-plan-container { max-width: 800px; margin: 0 auto; padding: 20px; font-family: sans-serif; }
.info-section { background: #f5f5f5; padding: 15px; border-radius: 8px; margin-bottom: 20px; }
.rutina-card { border: 1px solid #ccc; padding: 15px; margin-bottom: 10px; border-radius: 8px; }
.error { color: red; font-weight: bold; }
button { padding: 10px 20px; background: #4CAF50; color: white; border: none; border-radius: 4px; cursor: pointer; margin-top: 15px;}
button:disabled { background: #ccc; }
select { padding: 8px; width: 100%; margin-top: 5px; }
</style>