import { defineStore } from 'pinia'

export const useAuthStore = defineStore('auth', {
  state: () => ({
    token: localStorage.getItem('token') || null,

    idUsuario: localStorage.getItem('idUsuario')
      ? Number(localStorage.getItem('idUsuario'))
      : null,

    rol: localStorage.getItem('rol') || null,
  }),

  getters: {
    isAuthenticated: (state) => !!state.token,
  },

  actions: {
    login(token, idUsuario, rol) {
      this.token = token
      this.idUsuario = Number(idUsuario)
      this.rol = rol

      localStorage.setItem('token', token)
      localStorage.setItem('idUsuario', String(idUsuario))
      localStorage.setItem('rol', rol)
    },

    logout() {
      this.token = null
      this.idUsuario = null
      this.rol = null

      localStorage.removeItem('token')
      localStorage.removeItem('idUsuario')
      localStorage.removeItem('rol')
    },
  },
})
