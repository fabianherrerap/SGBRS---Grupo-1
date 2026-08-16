<script setup>
import { ref, computed } from 'vue';
import { useRouter } from 'vue-router';
import api from '../services/api';

const router = useRouter();

// Variables del formulario
const nombre = ref('');
const apellido = ref('');
const correo = ref('');
const contrasena = ref('');
const confirmarContrasena = ref('');
const selectedRole = ref('deportista');

// Variables de estado
const errorMsg = ref('');
const successMsg = ref('');
const showPassword = ref(false);

// Omitimos al "admin" del autoregistro por seguridad
const roles = [
  { id: 'deportista', label: 'Deportista', icon: 'bi-person-arms-up' },
  { id: 'entrenador', label: 'Entrenador', icon: 'bi-clipboard2-pulse' },
  { id: 'nutricionista', label: 'Nutricionista', icon: 'bi-heart-pulse-fill' }
];

const selectRole = (roleId) => {
  selectedRole.value = roleId;
};

// Se habilita el botón solo si todos los campos están llenos
const canSubmit = computed(() => {
  return nombre.value && apellido.value && correo.value && contrasena.value && confirmarContrasena.value;
});

const handleRegister = async () => {
  // Limpiamos mensajes previos
  errorMsg.value = '';
  successMsg.value = '';

  // Validación 1: Las contraseñas deben coincidir
  if (contrasena.value !== confirmarContrasena.value) {
    errorMsg.value = 'Las contraseñas no coinciden.';
    return;
  }

  // Validación 2: Longitud mínima (opcional, ajusta según tu backend)
  if (contrasena.value.length < 6) {
    errorMsg.value = 'La contraseña debe tener al menos 6 caracteres.';
    return;
  }

  try {
    // Asegúrate de que la ruta coincida con el endpoint de registro en tu AuthController
    await api.post('/api/auth/registro', {
      nombre: nombre.value,
      apellido: apellido.value,
      correo: correo.value,
      contrasena: contrasena.value,
      rol: selectedRole.value
    });

    // Si sale bien, mostramos mensaje de éxito y redirigimos al login tras 2 segundos
    successMsg.value = '¡Cuenta creada con éxito! Redirigiendo al inicio de sesión...';
    
    setTimeout(() => {
      router.push('/login');
    }, 2000);

  } catch (error) {
    console.error("Register error:", error);
    
    if (error.response?.status === 400) {
      // Si tu backend arroja un 400, suele ser porque el correo ya existe
      errorMsg.value = error.response.data || 'El correo ingresado ya está en uso.';
    } else if (error.code === 'ERR_NETWORK') {
      errorMsg.value = 'No se pudo conectar con el servidor.';
    } else {
      errorMsg.value = 'Ocurrió un error al registrar. Intente más tarde.';
    }
  }
};
</script>

<template>
    <div class="container-fluid p-0 login-wrapper py-5">
        <div class="row g-0 h-100 justify-content-center align-items-center">
            <div class="col-12 col-md-8 col-lg-6 col-xl-5 rounded-4 overflow-hidden">
                <div class="w-100 px-4 py-5 px-md-5 bg-white rounded-4 shadow-lg">

                    <div class="text-center mb-4">
                        <h2 class="fw-bold text-dark">Únete al SGBRS</h2>
                        <p class="text-muted small">Crea tu cuenta para comenzar</p>
                    </div>

                    <p class="fw-semibold text-dark mb-2 small">¿Qué tipo de usuario eres?</p>
                    <div class="row g-2 mb-4">
                        <div class="col-4" v-for="role in roles" :key="role.id">
                            <button type="button" @click="selectRole(role.id)"
                                :class="[
                                    'btn w-100 d-flex flex-column align-items-center justify-content-center gap-1 py-2 px-1 rounded-3 h-100',
                                    selectedRole === role.id ? 'btn-dark border-dark' : 'btn-outline-secondary'
                                ]">
                                <i class="bi fs-5" :class="role.icon"></i>
                                <span class="small fw-semibold" style="font-size: 0.75rem;">{{ role.label }}</span>
                            </button>
                        </div>
                    </div>

                    <form autocomplete="off" @submit.prevent="handleRegister">
                        
                        <div class="row g-3 mb-3">
                            <div class="col-md-6">
                                <label class="form-label fw-semibold text-muted small">Nombre</label>
                                <input v-model="nombre" type="text" class="form-control py-2" placeholder="Tu nombre" required />
                            </div>
                            <div class="col-md-6">
                                <label class="form-label fw-semibold text-muted small">Apellido</label>
                                <input v-model="apellido" type="text" class="form-control py-2" placeholder="Tu apellido" required />
                            </div>
                        </div>

                        <div class="mb-3">
                            <label class="form-label fw-semibold text-muted small">Correo Electrónico</label>
                            <input v-model="correo" type="email" class="form-control py-2" placeholder="tucorreo@ejemplo.com" required />
                        </div>

                        <div class="mb-3">
                            <label class="form-label fw-semibold text-muted small">Contraseña</label>
                            <div class="input-group">
                                <input v-model="contrasena" :type="showPassword ? 'text' : 'password'"
                                    class="form-control py-2 border-end-0" placeholder="Crea una contraseña" required />
                                <button class="btn btn-outline-secondary border-start-0 bg-transparent text-muted px-3"
                                    type="button" @click="showPassword = !showPassword" style="border-color: #dee2e6;" tabindex="-1">
                                    <i class="bi" :class="showPassword ? 'bi-eye-fill' : 'bi-eye-slash-fill'"></i>
                                </button>
                            </div>
                        </div>

                        <div class="mb-4">
                            <label class="form-label fw-semibold text-muted small">Confirmar Contraseña</label>
                            <input v-model="confirmarContrasena" :type="showPassword ? 'text' : 'password'"
                                class="form-control py-2" placeholder="Repite tu contraseña" required />
                        </div>

                        <button type="submit" :disabled="!canSubmit"
                            class="btn btn-dark w-100 py-3 d-flex align-items-center justify-content-center gap-2 fw-bold shadow-sm">
                            Registrarme
                        </button>
                    </form>

                    <div class="mt-4 text-center small">
                        <!-- Alerta de Error -->
                        <transition name="fade">
                            <div v-if="errorMsg" class="alert alert-danger py-2 mb-3 border-0 bg-danger-subtle text-danger fw-semibold" role="alert">
                                <i class="bi bi-exclamation-circle-fill me-2"></i>{{ errorMsg }}
                            </div>
                        </transition>

                        <!-- Alerta de Éxito -->
                        <transition name="fade">
                            <div v-if="successMsg" class="alert alert-success py-2 mb-3 border-0 bg-success-subtle text-success fw-semibold" role="alert">
                                <i class="bi bi-check-circle-fill me-2"></i>{{ successMsg }}
                            </div>
                        </transition>

                        <p class="mb-1 text-secondary fw-medium">¿Ya tienes una cuenta?</p>
                        <!-- Enlace para volver al login -->
                        <router-link to="/login" class="text-secondary-emphasis fw-bold text-decoration-none hover-underline">
                            Inicia sesión aquí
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
  /* Mantuve el degradado azul. Si usaste foto de fondo en el Login, pega aquí exactamente el mismo código CSS que usaste allá */
  background: linear-gradient(135deg, #577dc2, #2f4b7e);
}

/* Animación suave para cuando aparecen los mensajes de error/éxito 
.fade-enter-active, .fade-leave-active {
  transition: opacity 0.3s ease;
}
.fade-enter-from, .fade-leave-to {
  opacity: 0;
}
  */
</style>