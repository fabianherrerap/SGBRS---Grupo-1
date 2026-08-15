import { defineStore } from 'pinia';

export const usePlanDeportivoStore = defineStore('planDeportivo', {
  state: () => ({
    preparacionData: null,
    loading: false,
    error: null,
  }),
  actions: {
    //    Obtener la información previa del deportista
    async fetchPreparacion(deportistaId) {
      this.loading = true;
      this.error = null;
      try {
        const response = await fetch(`http://localhost:8080/api/planes-deportivos/preparacion/${deportistaId}`);
        if (!response.ok) throw new Error('Error al cargar la preparación');
        this.preparacionData = await response.json();
      } catch (error) {
        this.error = error.message;
      } finally {
        this.loading = false;
      }
    },

    async fetchPreparacion(deportistaId) {
      this.loading = true;
      this.error = null;
      try {
        // Recuperar el token guardado del login
        const token = localStorage.getItem('token'); 

        const response = await fetch(`http://localhost:8080/api/planes-deportivos/preparacion/${deportistaId}`, {
          method: 'GET',
          headers: {
            'Content-Type': 'application/json',
            'Authorization': `Bearer ${token}` // Aquí inyectas la seguridad
          }
        });

        if (!response.ok) throw new Error('Error al cargar la preparación');
        this.preparacionData = await response.json();
      } catch (error) {
        this.error = error.message;
      } finally {
        this.loading = false;
      }
    },

    //  Guardar el plan con sus 5 rutinas
    async crearPlan(planData) {
      this.loading = true;
      this.error = null;
      try {
        const response = await fetch('http://localhost:8080/api/planes-deportivos', {
          method: 'POST',
          headers: {
            'Content-Type': 'application/json',
          },
          body: JSON.stringify(planData),
        });
        if (!response.ok) throw new Error('Error al crear el plan');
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