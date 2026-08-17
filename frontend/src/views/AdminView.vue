<script setup>
import { ref, onMounted } from 'vue'
import { useRouter } from 'vue-router'
import api from '../services/api'
import { useAuthStore } from '../stores/auth'

const router = useRouter()
const authStore = useAuthStore()

const usuariosActivos = ref([])
const deportistasBaneados = ref([])
const entrenadoresBaneados = ref([])
const nutricionistasBaneados = ref([])

const estadisticas = ref({
  totalUsuarios: 0,
  usuariosBaneados: 0,
  deportistas: 0,
  entrenadores: 0,
  nutricionistas: 0
})

const cargando = ref(true)
const error = ref('')

const convertirAArray = (data) => {
  let resultado = data

  // Por si el backend manda el JSON serializado más de una vez
  for (let i = 0; i < 5 && typeof resultado === 'string'; i++) {
    try {
      resultado = JSON.parse(resultado)
    } catch (error) {
      console.error('Error convirtiendo lista:', error)
      return []
    }
  }

  return Array.isArray(resultado) ? resultado : []
}

const cargarDatos = async () => {
  try {
    cargando.value = true
    error.value = ''

    const [usuarios, dep, ent, nut, stats] = await Promise.all([
      api.get('/api/admin/usuarios'),
      api.get('/api/admin/deportistas/baneados'),
      api.get('/api/admin/entrenadores/baneados'),
      api.get('/api/admin/nutricionistas/baneados'),
      api.get('/api/admin/estadisticas')
    ])

    usuariosActivos.value = convertirAArray(usuarios.data)
    deportistasBaneados.value = convertirAArray(dep.data)
    entrenadoresBaneados.value = convertirAArray(ent.data)
    nutricionistasBaneados.value = convertirAArray(nut.data)
    estadisticas.value = stats.data




  } catch (err) {
    console.error('Error cargando datos:', err)
    error.value = 'No se pudieron cargar los datos del administrador.'
  } finally {
    cargando.value = false
  }
}


const banearUsuario = async (idUsuario) => {
  const confirmar = window.confirm(
    '¿Seguro que deseas banear este usuario?'
  )

  if (!confirmar) return

  try {
    await api.patch(`/api/admin/usuarios/${idUsuario}/banear`)
    await cargarDatos()
  } catch (err) {
    console.error('Error baneando usuario:', err)
    alert('No se pudo banear al usuario.')
  }
}

const desbanearUsuario = async (idUsuario) => {
  try {
    await api.patch(`/api/admin/usuarios/${idUsuario}/desbanear`)
    await cargarDatos()
  } catch (err) {
    console.error('Error desbaneando usuario:', err)
    alert('No se pudo desbanear al usuario.')
  }
}

const eliminarUsuario = async (idUsuario) => {
  const confirmar = window.confirm(
    '¿Seguro que deseas eliminar este usuario?'
  )

  if (!confirmar) return

  try {
    await api.delete(`/api/admin/usuarios/${idUsuario}`)
    await cargarDatos()
  } catch (err) {
    console.error('Error eliminando usuario:', err)
    alert('No se pudo eliminar al usuario.')
  }
}

const obtenerId = (usuario) => {
  return usuario.idUsuario ?? usuario.id_usuario ?? usuario.id
}

const cerrarSesion = () => {
  authStore.logout()
  router.push('/login')
}

onMounted(cargarDatos)
</script>

<template>
  <div class="min-vh-100 bg-light">

    <!-- BARRA SUPERIOR -->
    <nav class="navbar navbar-dark admin-navbar shadow-sm">
      <div class="container d-flex justify-content-between">
        <span class="navbar-brand fw-bold">
          <i class="bi bi-shield-fill me-2"></i>
          Panel de Administrador
        </span>

        <button class="btn btn-outline-light btn-sm" @click="cerrarSesion">
          <i class="bi bi-box-arrow-right me-1"></i>
          Cerrar sesión
        </button>
      </div>
    </nav>

    <main class="container py-4">

      <!-- TÍTULO -->
      <div class="d-flex justify-content-between align-items-center mb-4">
        <div>
          <h2 class="fw-bold mb-1">Administración del sistema</h2>
          <p class="text-secondary mb-0">
            Gestión general de usuarios
          </p>
        </div>

        <button
          class="btn admin-outline-btn"
          @click="cargarDatos"
        >
          <i class="bi bi-arrow-clockwise me-1"></i>
          Actualizar
        </button>
      </div>


      <!-- CARGANDO -->
      <div v-if="cargando" class="text-center py-5">
        <div class="spinner-border admin-text"></div>
        <p class="text-secondary mt-3">
          Cargando información...
        </p>
      </div>


      <!-- ERROR -->
      <div v-else-if="error" class="alert alert-danger">
        {{ error }}
      </div>


      <template v-else>

        <!-- ESTADÍSTICAS -->
        <div class="row g-3 mb-4">

          <div class="col-md-6 col-lg">
            <div class="card border-0 shadow-sm h-100">
              <div class="card-body">
                <span class="text-secondary">Total de usuarios</span>
                <div class="admin-number">
                  {{ estadisticas.totalUsuarios }}
                </div>
              </div>
            </div>
          </div>


          <div class="col-md-6 col-lg">
            <div class="card border-0 shadow-sm h-100">
              <div class="card-body">
                <span class="text-secondary">Deportistas</span>
                <div class="admin-number">
                  {{ estadisticas.deportistas }}
                </div>
              </div>
            </div>
          </div>


          <div class="col-md-6 col-lg">
            <div class="card border-0 shadow-sm h-100">
              <div class="card-body">
                <span class="text-secondary">Entrenadores</span>
                <div class="admin-number">
                  {{ estadisticas.entrenadores }}
                </div>
              </div>
            </div>
          </div>


          <div class="col-md-6 col-lg">
            <div class="card border-0 shadow-sm h-100">
              <div class="card-body">
                <span class="text-secondary">Nutricionistas</span>
                <div class="admin-number">
                  {{ estadisticas.nutricionistas }}
                </div>
              </div>
            </div>
          </div>


          <div class="col-md-6 col-lg">
            <div class="card border-0 shadow-sm h-100">
              <div class="card-body">
                <span class="text-secondary">Usuarios baneados</span>
                <div class="admin-number">
                  {{ estadisticas.usuariosBaneados }}
                </div>
              </div>
            </div>
          </div>

        </div>


        <!-- USUARIOS ACTIVOS -->
        <div class="card border-0 shadow-sm mb-4">

          <div class="card-header bg-white py-3">
            <h5 class="mb-0">
              <i class="bi bi-people-fill admin-text me-2"></i>
              Usuarios activos
            </h5>
          </div>

          <div class="card-body">

            <div
              v-if="usuariosActivos.length === 0"
              class="text-center text-secondary py-4"
            >
              No hay usuarios activos.
            </div>


            <div
              v-for="usuario in usuariosActivos"
              :key="obtenerId(usuario)"
              class="usuario"
            >

              <div>
                <div class="fw-semibold">
                  {{ usuario.nombreUsuario }}
                  {{ usuario.apellidoUsuario }}
                </div>

                <small class="text-secondary d-block">
                  {{ usuario.correoUsuario }}
                </small>

                <span class="badge admin-badge mt-1">
                  {{ usuario.rol }}
                </span>
              </div>


              <div class="d-flex gap-2">

                <button
                  class="btn btn-sm admin-outline-btn"
                  @click="banearUsuario(obtenerId(usuario))"
                >
                  <i class="bi bi-person-slash me-1"></i>
                  Banear
                </button>

                <button
                  class="btn btn-sm btn-outline-danger"
                  @click="eliminarUsuario(obtenerId(usuario))"
                >
                  <i class="bi bi-trash me-1"></i>
                  Eliminar
                </button>

              </div>

            </div>

          </div>
        </div>


        <!-- USUARIOS BANEADOS -->
        <div class="card border-0 shadow-sm">

          <div class="card-header bg-white py-3">
            <h5 class="mb-0">
              <i class="bi bi-person-x-fill admin-text me-2"></i>
              Usuarios baneados
            </h5>
          </div>


          <div class="card-body">

            <!-- DEPORTISTAS -->
            <div class="grupo-baneado">

              <h6 class="fw-bold">
                Deportistas
                <span class="badge admin-badge ms-1">
                  {{ deportistasBaneados.length }}
                </span>
              </h6>

              <p
                v-if="deportistasBaneados.length === 0"
                class="text-secondary"
              >
                No hay deportistas baneados.
              </p>


              <div
                v-for="usuario in deportistasBaneados"
                :key="obtenerId(usuario)"
                class="usuario"
              >

                <div>
                  <div class="fw-semibold">
                    {{ usuario.nombreUsuario }}
                    {{ usuario.apellidoUsuario }}
                  </div>

                  <small class="text-secondary">
                    {{ usuario.correoUsuario }}
                  </small>
                </div>


                <div class="d-flex gap-2">

                  <button
                    class="btn btn-sm admin-btn"
                    @click="desbanearUsuario(obtenerId(usuario))"
                  >
                    Desbanear
                  </button>

                  <button
                    class="btn btn-sm btn-outline-danger"
                    @click="eliminarUsuario(obtenerId(usuario))"
                  >
                    Eliminar
                  </button>

                </div>

              </div>
            </div>


            <!-- ENTRENADORES -->
            <div class="grupo-baneado">

              <h6 class="fw-bold">
                Entrenadores
                <span class="badge admin-badge ms-1">
                  {{ entrenadoresBaneados.length }}
                </span>
              </h6>

              <p
                v-if="entrenadoresBaneados.length === 0"
                class="text-secondary"
              >
                No hay entrenadores baneados.
              </p>


              <div
                v-for="usuario in entrenadoresBaneados"
                :key="obtenerId(usuario)"
                class="usuario"
              >

                <div>
                  <div class="fw-semibold">
                    {{ usuario.nombreUsuario }}
                    {{ usuario.apellidoUsuario }}
                  </div>

                  <small class="text-secondary">
                    {{ usuario.correoUsuario }}
                  </small>
                </div>


                <div class="d-flex gap-2">

                  <button
                    class="btn btn-sm admin-btn"
                    @click="desbanearUsuario(obtenerId(usuario))"
                  >
                    Desbanear
                  </button>

                  <button
                    class="btn btn-sm btn-outline-danger"
                    @click="eliminarUsuario(obtenerId(usuario))"
                  >
                    Eliminar
                  </button>

                </div>

              </div>
            </div>


            <!-- NUTRICIONISTAS -->
            <div class="grupo-baneado">

              <h6 class="fw-bold">
                Nutricionistas
                <span class="badge admin-badge ms-1">
                  {{ nutricionistasBaneados.length }}
                </span>
              </h6>

              <p
                v-if="nutricionistasBaneados.length === 0"
                class="text-secondary"
              >
                No hay nutricionistas baneados.
              </p>


              <div
                v-for="usuario in nutricionistasBaneados"
                :key="obtenerId(usuario)"
                class="usuario"
              >

                <div>
                  <div class="fw-semibold">
                    {{ usuario.nombreUsuario }}
                    {{ usuario.apellidoUsuario }}
                  </div>

                  <small class="text-secondary">
                    {{ usuario.correoUsuario }}
                  </small>
                </div>


                <div class="d-flex gap-2">

                  <button
                    class="btn btn-sm admin-btn"
                    @click="desbanearUsuario(obtenerId(usuario))"
                  >
                    Desbanear
                  </button>

                  <button
                    class="btn btn-sm btn-outline-danger"
                    @click="eliminarUsuario(obtenerId(usuario))"
                  >
                    Eliminar
                  </button>

                </div>

              </div>
            </div>

          </div>
        </div>

      </template>

    </main>
  </div>
</template>


<style scoped>

.admin-navbar {
  background-color: #c8102e;
}

.admin-text {
  color: #c8102e;
}

.admin-number {
  color: #c8102e;
  font-size: 2rem;
  font-weight: 700;
  margin-top: 5px;
}

.admin-btn {
  background-color: #c8102e;
  border-color: #c8102e;
  color: white;
}

.admin-btn:hover {
  background-color: #a50d26;
  border-color: #a50d26;
  color: white;
}

.admin-outline-btn {
  background-color: white;
  border: 1px solid #c8102e;
  color: #c8102e;
}

.admin-outline-btn:hover {
  background-color: #c8102e;
  border-color: #c8102e;
  color: white;
}

.admin-badge {
  background-color: #f8d7dd;
  color: #c8102e;
}

.usuario {
  display: flex;
  justify-content: space-between;
  align-items: center;
  gap: 20px;

  padding: 15px 5px;

  border-bottom: 1px solid #eeeeee;
}

.usuario:last-child {
  border-bottom: none;
}

.grupo-baneado {
  padding: 15px 5px;
  border-bottom: 1px solid #dddddd;
}

.grupo-baneado:last-child {
  border-bottom: none;
}

@media (max-width: 650px) {

  .usuario {
    flex-direction: column;
    align-items: flex-start;
  }

}

</style>
