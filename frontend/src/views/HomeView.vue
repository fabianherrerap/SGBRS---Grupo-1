<script setup>
import { useRouter } from 'vue-router';

// Inicializamos el router dentro del componente
const router = useRouter();

// Función para navegar a la creación del plan
const irACrearPlan = (id) => {
  router.push({ name: 'crear-plan', params: { id: id } });
}
</script>

<template>
  <div class="home">
    <!-- Encabezado de tu vista -->
    <h1>Mi primera vista en Vue 3 funciona</h1>
    <p>Este es el proyecto de fundamentos de ingeniería en software.</p>
    
    <!-- Sección de la lista de deportistas -->
    <div class="seccion-deportistas">
      <h2>Lista de Deportistas</h2>
      <!-- Ejemplo de un botón que usa tu función -->
      <button @click="irACrearPlan(1)" class="btn-navegacion">
        Crear Plan para el Deportista 1
      </button>
    </div>
  </div>
</template>

<style scoped>
.home {
  text-align: center;
  margin-top: 50px;
  font-family: sans-serif;
}

h1 {
  color: #42b883; /* El color verde oficial de Vue */
}

.seccion-deportistas {
  margin-top: 40px;
  padding: 20px;
  border: 1px solid #ddd;
  border-radius: 8px;
  display: inline-block;
}

.btn-navegacion {
  padding: 10px 20px;
  background-color: #42b883;
  color: white;
  border: none;
  border-radius: 4px;
  cursor: pointer;
  font-size: 16px;
  transition: background-color 0.3s;
}

.btn-navegacion:hover {
  background-color: #33a06f;
}
</style>