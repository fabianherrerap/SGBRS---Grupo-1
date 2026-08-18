<script setup>
import { ref, computed } from 'vue';
import { useRouter } from 'vue-router';
import api from '../services/api';
import { useAuthStore } from "../stores/auth";

const authStore = useAuthStore();
const router = useRouter();

const correo = ref('');
const contrasena = ref('');
const errorMsg = ref('');
const showPassword = ref(false);
const selectedRole = ref('deportista');

const roles = [
  { id: 'deportista', label: 'Deportista', icon: 'bi-person-arms-up' },
  { id: 'entrenador', label: 'Entrenador', icon: 'bi-clipboard2-pulse' },
  { id: 'nutricionista', label: 'Nutricionista', icon: 'bi-heart-pulse-fill' },
  { id: 'admin', label: 'Administrador', icon: 'bi-shield-lock' },
];

const rutasPorRol = {
  deportista: '/deportista',
  entrenador: '/entrenador',
  nutricionista: '/nutricionista',
  admin: '/admin',
};

const canSubmit = computed(() => correo.value && contrasena.value);

const selectRole = (roleId) => {
  selectedRole.value = roleId;
  errorMsg.value = '';
};

const handleLogin = async () => {
  errorMsg.value = '';

  if (!correo.value || !contrasena.value) {
    errorMsg.value = 'Debes ingresar tu correo y contraseña.';
    return;
  }

  try {
    const response = await api.post('/api/auth/login',
    {
      correo: correo.value,
      contrasena: contrasena.value,
      rol: selectedRole.value
    });

    const { token, rol, idUsuario } = response.data

    authStore.login(token, idUsuario, rol)

    router.push(rutasPorRol[rol] || '/');

  }
  catch (error) {
    console.error("Login error:", error);
    if (error.response?.status === 403 && error.response?.data?.error === 'La cuenta está baneada') {
      errorMsg.value = 'Tu cuenta está baneada. Contacta con un administrador.';
    }
    else if (error.response?.status === 403 || error.response?.status === 500) {
      errorMsg.value = 'Correo, contraseña o tipo de usuario incorrectos.';
    }
    else if (error.code === 'ERR_NETWORK') {
      errorMsg.value = 'No se pudo conectar con el servidor.';
    }
    else {
      errorMsg.value = 'Ocurrió un error inesperado. Intente más tarde.';
    }
  }
};
</script>

<template>
    <div class="container-fluid p-0 login-wrapper py-5">
        <div class="row g-0 h-100 justify-content-center align-items-center">

            <div class="col-12 col-sm-8 col-md-6 col-lg-5 col-xl-4 rounded-4 overflow-hidden">

                <div class="w-100 px-4 py-5 px-md-5 bg-white rounded-4 shadow-lg">

                    <div class="text-center mb-4">
                        <h2 class="fw-bold text-dark">Ingresa al SGBRS</h2>
                        <p class="text-muted small">Sistema de Gestión de Bienestar y Rutinas Saludables</p>
                    </div>

                    <p class="fw-semibold text-dark mb-2 small">¿Cómo ingresas hoy?</p>
                    <p class="text-muted small mb-3">Selecciona tu tipo de usuario</p>

                    <div class="row g-2 mb-4">
                        <div class="col-6" v-for="role in roles" :key="role.id">
                            <button
                                type="button"
                                @click="selectRole(role.id)"
                                :class="[
                                    'btn w-100 text-start d-flex align-items-center gap-2 py-2 px-3 rounded-3',
                                    selectedRole === role.id
                                        ? 'btn-dark border-dark'
                                        : 'btn-outline-secondary'
                                ]"
                            >
                                <i class="bi" :class="role.icon"></i>
                                <span class="small fw-semibold">{{ role.label }}</span>
                            </button>
                        </div>
                    </div>

                    <form autocomplete="off" @submit.prevent="handleLogin">

                        <div class="mb-4">
                            <label class="form-label fw-semibold text-muted small">Correo Electrónico</label>
                            <input v-model="correo" type="email"
                                class="form-control form-control-lg fs-6 py-3 input-usach" placeholder="tucorreo@ejemplo.com"
                                required autofocus />
                        </div>

                        <div class="mb-4">
                            <label class="form-label fw-semibold text-muted small">Contraseña</label>
                            <div class="input-group">
                                <input v-model="contrasena" :type="showPassword ? 'text' : 'password'"
                                    class="form-control form-control-lg fs-6 py-3 input-usach border-end-0"
                                    :placeholder="showPassword ? 'Tu contraseña' : '••••••••'" required />
                                <button class="btn btn-outline-secondary border-start-0 bg-transparent text-muted px-3"
                                    type="button" @click="showPassword = !showPassword" style="border-color: #dee2e6;"
                                    tabindex="-1">
                                    <i class="bi" :class="showPassword ? 'bi-eye-fill' : 'bi-eye-slash-fill'"></i>
                                </button>
                            </div>
                        </div>

                        <button type="submit" :disabled="!canSubmit"
                            class="btn btn-dark w-100 py-3 d-flex align-items-center justify-content-center gap-2 fw-bold shadow-sm">
                            Ingresar
                        </button>
                    </form>

                    <div class="mt-4 text-center small">
                        <transition name="fade">
                            <div v-if="errorMsg"
                                class="alert alert-danger py-2 mb-3 border-0 bg-danger-subtle text-danger fw-semibold"
                                role="alert">
                                <i class="bi bi-exclamation-circle-fill me-2"></i>{{ errorMsg }}
                            </div>
                        </transition>

                        <p class="mb-1 mt-3 text-secondary fw-medium">¿No tienes una cuenta?</p>
                        <router-link to="/signup" class="text-dark fw-bold text-decoration-none hover-underline">
                            Regístrate aquí
                        </router-link>
                    </div>

                </div>
            </div>
        </div>
    </div>
</template>

<style scoped>
.login-wrapper {
  min-height: 100vh;
  background: linear-gradient(135deg, #577dc2, #2f4b7e);
}

.login-wrapper .col-11 {
  max-width: 420px;
}
</style>
