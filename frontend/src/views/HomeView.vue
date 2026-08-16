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
  <main class="container py-5">
    <div class="text-center mb-5">
      <h1 class="display-6">Mi primera vista en Vue 3 funciona</h1>
      <p class="lead text-body-secondary mb-0">
        Este es el proyecto de fundamentos de ingeniería en software.
      </p>
    </div>

    <section class="row justify-content-center">
      <div class="col-12 col-md-8 col-lg-6">
        <div class="card shadow-sm">
          <div class="card-body text-center p-4">
            <h2 class="h4 card-title mb-3">Lista de Deportistas</h2>
            <button class="btn btn-primary" type="button" @click="irACrearPlan(1)">
              Crear Plan para el Deportista 1
            </button>
          </div>
        </div>
      </div>
    </section>
  </main>
</template>
