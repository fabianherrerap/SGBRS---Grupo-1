import { defineStore } from 'pinia';

const buildHeaders = () => {
  const headers = { 'Content-Type': 'application/json' };
  const token = localStorage.getItem('token');

  if (token && token !== 'null' && token !== 'undefined') {
    headers.Authorization = `Bearer ${token}`;
  }

  return headers;
};

export const usePlanDeportivoStore = defineStore('planDeportivo', {
  state: () => ({
    preparacionData: null,
    loading: false,
    error: null,
  }),
  actions: {
    async fetchPreparacion(deportistaId) {
      this.loading = true;
      this.error = null;
      try {
        const response = await fetch(`http://localhost:8080/api/planes-deportivos/preparacion/${deportistaId}`, {
          method: 'GET',
          headers: buildHeaders(),
        });

        if (!response.ok) throw new Error('Error al cargar la preparación');
        this.preparacionData = await response.json();
      } catch (error) {
        this.error = error.message;
      } finally {
        this.loading = false;
      }
    },

    // Guardar el plan semanal con sus 25 rutinas
    async crearPlan(planData) {
      this.loading = true;
      this.error = null;
      try {
        const response = await fetch('http://localhost:8080/api/planes-deportivos', {
          method: 'POST',
          headers: buildHeaders(),
          body: JSON.stringify(planData),
        });
        if (!response.ok) {
          const body = await response.json().catch(() => null);
          throw new Error(body?.message || body?.error || 'Error al crear el plan');
        }
        return await response.json(); // Retorna el mensaje de éxito
      } catch (error) {
        this.error = error.message;
        throw error;
      } finally {
        this.loading = false;
      }
    }
  }
});
