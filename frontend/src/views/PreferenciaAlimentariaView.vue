<template>
  <div class="container mt-5">
    <h1>Registrar preferencia alimentaria</h1>

    <form @submit.prevent="registrarPreferencia">

      <div class="mb-3">
        <label for="alimento" class="form-label">
          Alimento
        </label>

        <input
          id="alimento"
          v-model="alimento"
          type="text"
          class="form-control"
          placeholder="Ingrese un alimento"
          required
        >
      </div>

      <div class="mb-3">
        <label for="preferencia" class="form-label">
          Preferencia
        </label>

        <select
          id="preferencia"
          v-model="preferencia"
          class="form-select"
          required
        >
          <option value="">Seleccione una opción</option>
          <option value="FAVORITO">Favorito</option>
          <option value="GUSTA">Le gusta</option>
          <option value="NEUTRAL">Neutral</option>
          <option value="NO_GUSTA">No le gusta</option>
        </select>
      </div>

      <button type="submit" class="btn btn-primary">
        Registrar preferencia
      </button>

    </form>

    <div v-if="mensaje" class="alert alert-success mt-4">
      {{ mensaje }}
    </div>
  </div>
</template>

<script setup>
import { ref } from 'vue'

const alimento = ref('')
const preferencia = ref('')
const mensaje = ref('')

function registrarPreferencia() {
  mensaje.value =
    `Preferencia registrada: ${alimento.value} - ${preferencia.value}`
}
</script>
