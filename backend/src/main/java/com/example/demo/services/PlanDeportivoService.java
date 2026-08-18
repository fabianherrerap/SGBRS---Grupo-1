package com.example.demo.services;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.example.demo.repositories.PlanDeportivoRepository;
import com.example.demo.entities.PlanDeportivo;
import com.example.demo.dto.PlanDeportivoreqDTO;
import com.example.demo.entities.Ejercicio;
import com.example.demo.entities.Limitacion;
import com.example.demo.entities.Valoracion;
import com.example.demo.entities.Deportista;
import com.example.demo.dto.RutinaDTO;
import com.example.demo.entities.Rutina;
import com.example.demo.dto.PlanDeportivoPreparacionDTO;
import com.example.demo.dto.DeportistaPreparacionDTO;
import com.example.demo.dto.EjercicioPreparacionDTO;
import com.example.demo.dto.LimitacionPreparacionDTO;
import com.example.demo.dto.PlanDeportivoResumenDTO;
import com.example.demo.dto.ValoracionResumenDTO;
import com.example.demo.dto.PlanDeportistaResponseDTO;


import java.util.List;
import java.util.Map;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;

@Service
public class PlanDeportivoService {

    private static final Set<String> DIAS_SEMANA = Set.of(
        "LUNES", "MARTES", "MIERCOLES", "JUEVES", "VIERNES", "SABADO", "DOMINGO"
    );

    private final DeportistaService deportistaServ;
    private final EjercicioService ejercicioServ;
    private final ValoracionService valoracionServ;
    private final PlanDeportivoRepository planSemanalRepo;
    private final RutinaService rutinaService;

    // Spring inyecta automáticamente todos los componentes requeridos
    public PlanDeportivoService(DeportistaService deportistaServ, 
                               EjercicioService ejercicioServ, 
                               ValoracionService valoracionServ, 
                               PlanDeportivoRepository planSemanalRepo,
                               RutinaService rutinaService) {
        this.deportistaServ = deportistaServ;
        this.ejercicioServ = ejercicioServ;
        this.valoracionServ = valoracionServ;
        this.planSemanalRepo = planSemanalRepo;
        this.rutinaService = rutinaService;
    }    

    /**
     * PANTALLA 1: Obtener información previa del deportista para la preparación.
     * @param deportistaId
     * @return se retorna un DTO con la información necesaria
     */
    @Transactional(readOnly = true)
    public PlanDeportivoPreparacionDTO obtenerDatosFichaDeportista(Long deportistaId) {
        // 1. Obtener datos clave del deportista
        Deportista infoDeportista = deportistaServ.obtenerPerfilConLimitaciones(deportistaId);
        
        // 2. Buscar historial de planes semanales anteriores
        List <PlanDeportivo> historialPlanes = planSemanalRepo.findByDeportistas_IdUsuario(deportistaId);
        
        // 3. RF: Obtener las últimas valoraciones de rutinas (se solicitan las últimas 7)
        List <Valoracion> valoracionesRecientes = valoracionServ.obtenerUltimasValoraciones(deportistaId);
        
        // 4. RF: Filtrar de forma automática el catálogo de ejercicios según las restricciones del deportista
        Limitacion lesion = infoDeportista.getLesion();
        String filtroLesion = lesion != null ? lesion.getDescripcion() : null;
        List<Ejercicio> ejerciciosFiltrados = ejercicioServ.obtenerEjerciciosPorLesion(filtroLesion);

        return new PlanDeportivoPreparacionDTO(
            convertirDeportista(infoDeportista),
            historialPlanes.stream().map(this::convertirPlan).toList(),
            valoracionesRecientes.stream().map(this::convertirValoracion).toList(),
            ejerciciosFiltrados.stream().map(this::convertirEjercicio).toList()
        );
    }

    /**
     * Convierte un deportista en un DTO
     * @param deportista
     * @return DTO {@link DeportistaPreparacionDTO}
     */
    private DeportistaPreparacionDTO convertirDeportista(Deportista deportista) {
        List<LimitacionPreparacionDTO> limitaciones = deportista.getLimitaciones() == null
            ? List.of()
            : deportista.getLimitaciones().stream().map(this::convertirLimitacion).toList();
        Limitacion lesion = deportista.getLesion();

        return new DeportistaPreparacionDTO(
            deportista.getIdUsuario(),
            deportista.getNombreUsuario(),
            deportista.getApellidoUsuario(),
            deportista.getEdad(),
            deportista.getSexo(),
            deportista.getAltura(),
            deportista.getPesoKg(),
            deportista.getNivelFisico(),
            deportista.getRachaActual(),
            limitaciones, lesion == null ? null : convertirLimitacion(lesion),
                deportistaServ.obtenerMetaPersonal(deportista.getIdUsuario())


        );
    }

    /**
     * Convierte una limitación en un DTO
     * @param limitacion
     * @return DTO {@link LimitacionPreparacionDTO}
     */
    private LimitacionPreparacionDTO convertirLimitacion(Limitacion limitacion) {
        return new LimitacionPreparacionDTO(
            limitacion.getIdLimitacion(),
            limitacion.getTipo(),
            limitacion.getDescripcion(),
            limitacion.getSeveridad()
        );
    }
    /**
     * Convierte un plan en un DTO
     * @param plan
     * @return DTO {@link PlanDeportivoResumenDTO}
     */
    private PlanDeportivoResumenDTO convertirPlan(PlanDeportivo plan) {
        return new PlanDeportivoResumenDTO(plan.getId(), plan.getEntrenadorId(), plan.getEstado());
    }   

    /**
     * Convierte una valoración en un DTO
     * @param valoracion
     * @return DTO {@link ValoracionResumenDTO}
     */
    private ValoracionResumenDTO convertirValoracion(Valoracion valoracion) {
        return new ValoracionResumenDTO(
            valoracion.getIdValoracion(),
            valoracion.getPuntuacion(),
            valoracion.getComentario(),
            valoracion.getFecha() == null ? null : valoracion.getFecha().toString(),
            valoracion.getRutina() == null ? null : valoracion.getRutina().getSesionId()
        );
    }

    /**
     * Convierte un ejercicio en un DTO
     * @param ejercicio
     * @return DTO {@link EjercicioPreparacionDTO}
     */
    private EjercicioPreparacionDTO convertirEjercicio(Ejercicio ejercicio) {
        return new EjercicioPreparacionDTO(
            ejercicio.getIdEjercicio(),
            ejercicio.getNombre(),
            ejercicio.getDescripcion(),
            ejercicio.getTipo(),
            ejercicio.getLesion(),
            ejercicio.getSeries(),
            ejercicio.getRepeticiones(),
            ejercicio.getDuracionMinutos(),
            ejercicio.getDuracionSegundos(),
            ejercicio.getEquipoNecesario()
        );
    }

    /**
     * Método de Soporte Interno (Sin versión de controlador)
     * Valida los descansos y las 5 variantes de cada día de entrenamiento.
     */
    private void validarReglasVariantes(PlanDeportivoreqDTO request) {
        List<String> descansosRecibidos = request.getDiasDescanso();
        if (descansosRecibidos == null || descansosRecibidos.size() != 2) {
            throw new IllegalArgumentException("El plan debe indicar exactamente 2 días de descanso.");
        }

        Set<String> diasDescanso = descansosRecibidos.stream()
            .map(this::normalizarDia)
            .collect(Collectors.toSet());
        if (diasDescanso.size() != 2) {
            throw new IllegalArgumentException("Los 2 días de descanso deben ser distintos.");
        }
        if (!DIAS_SEMANA.containsAll(diasDescanso)) {
            throw new IllegalArgumentException("Los días de descanso deben ser días válidos de la semana.");
        }

        RutinaDTO rutinasdto = request.getRutinas();
        if (rutinasdto == null || rutinasdto.getRutinas() == null || rutinasdto.getRutinas().size() != 25) {
            throw new IllegalArgumentException("El plan semanal debe contener exactamente 25 rutinas.");
        }

        List<Rutina> rutinas = rutinasdto.getRutinas();
        if (rutinas.stream().anyMatch(rutina -> rutina == null || rutina.getTipo() == null || rutina.getDia() == null)) {
            throw new IllegalArgumentException("Todas las rutinas deben indicar un día y un tipo.");
        }

        for (Rutina rutina : rutinas) {
            rutina.setDia(normalizarDia(rutina.getDia()));
            if (!DIAS_SEMANA.contains(rutina.getDia())) {
                throw new IllegalArgumentException("Cada rutina debe pertenecer a un día válido de la semana.");
            }
            if (diasDescanso.contains(rutina.getDia())) {
                throw new IllegalArgumentException("Un día de descanso no puede contener rutinas.");
            }
        }

        Set<String> diasEntrenamiento = DIAS_SEMANA.stream()
            .filter(dia -> !diasDescanso.contains(dia))
            .collect(Collectors.toSet());
        Map<String, List<Rutina>> rutinasPorDia = rutinas.stream()
            .collect(Collectors.groupingBy(Rutina::getDia));

        if (!rutinasPorDia.keySet().equals(diasEntrenamiento)) {
            throw new IllegalArgumentException("El plan debe contener rutinas para exactamente 5 días de entrenamiento.");
        }

        for (String dia : diasEntrenamiento) {
            validarRutinasDelDia(dia, rutinasPorDia.get(dia));
        }
    }

    private void validarRutinasDelDia(String dia, List<Rutina> rutinas) {
        if (rutinas == null || rutinas.size() != 5) {
            throw new IllegalArgumentException("El día " + dia + " debe contener exactamente 5 rutinas.");
        }

        long normales = rutinas.stream().filter(rutina -> "NORMAL".equalsIgnoreCase(rutina.getTipo())).count();
        long intensidadBaja = rutinas.stream().filter(rutina -> "INTENSIDAD BAJA".equalsIgnoreCase(rutina.getTipo())).count();
        long ocupadas = rutinas.stream().filter(rutina -> "OCUPADO".equalsIgnoreCase(rutina.getTipo())).count();

        if (normales != 1 || intensidadBaja != 1 || ocupadas != 3) {
            throw new IllegalArgumentException(
                "El día " + dia + " debe contener 1 rutina NORMAL, 1 INTENSIDAD BAJA y 3 OCUPADO."
            );
        }

        int limiteSegundos = 30 * 60;
        for (Rutina rutina : rutinas) {
            if (rutina.getEjercicios() == null || rutina.getEjercicios().isEmpty()) {
                throw new IllegalArgumentException("Cada rutina debe contener al menos un ejercicio.");
            }

            if ("OCUPADO".equalsIgnoreCase(rutina.getTipo()) && calcularDuracion(rutina) > limiteSegundos) {
                throw new IllegalArgumentException("Las rutinas para días ocupados no pueden superar los 30 minutos.");
            }

            if ("INTENSIDAD BAJA".equalsIgnoreCase(rutina.getTipo())) {
                for (Ejercicio ejercicio : rutina.getEjercicios()) {
                    if (!esEjercicioBajaIntensidad(ejercicio)) {
                        throw new IllegalArgumentException("Las rutinas de intensidad baja deben contener ejercicios de meditación o estiramiento.");
                    }
                }
            }
        }
    }

    private String normalizarDia(String dia) {
        return dia == null ? null : dia.trim().toUpperCase();
    }

    private int calcularDuracion(Rutina rutina) {
        return rutina.getEjercicios().stream()
            .mapToInt(ejercicioServ::obtenerDuracionTotalEnSegundos)
            .sum();
    }

    private boolean esEjercicioBajaIntensidad(Ejercicio ejercicio) {
        if (ejercicio == null || ejercicio.getTipo() == null) {
            return false;
        }

        String tipo = ejercicio.getTipo().trim();
        return "MOVILIDAD".equalsIgnoreCase(tipo)
            || "MEDITACION".equalsIgnoreCase(tipo)
            || "ESTIRAMIENTO".equalsIgnoreCase(tipo);
    }


    /**
     * PANTALLA 2: Generar y asignar plan de entrenamiento
     * @param request (PlanDeportivoreqDTO)
     */
    @Transactional
    public void generarYAsignarPlan(PlanDeportivoreqDTO request) {
        if (request == null) {
            throw new IllegalArgumentException("Los datos del plan son obligatorios.");
        }

        // Ejecutar validación interna de las reglas de negocio del caso de uso
        validarReglasVariantes(request);

        // Mapear el DTO a la entidad de persistencia (JPA/Hibernate)
        PlanDeportivo nuevoPlan = new PlanDeportivo();
        nuevoPlan.setEntrenadorId(request.getEntrenadorId());
        nuevoPlan.setEstado("VALIDO");
        // buscar Deportista
        Deportista deportista = deportistaServ.sobtenerPerfilPorId(request.getDeportistaId());
        // guardar deportista en la lista de deportistas que pertenecen al plan
        nuevoPlan.getDeportistas().add(deportista);

        // PlanDeportivo no tiene cascada hacia Rutina: primero se persiste el plan.
        PlanDeportivo planPersistido = planSemanalRepo.save(nuevoPlan);

        for (Rutina rutina : request.getRutinas().getRutinas()) {
            rutina.setPlanDeportivo(planPersistido);
            rutinaService.guardarRutina(rutina);
        }
    }

    @Transactional(readOnly = true)
    public Optional<PlanDeportistaResponseDTO> obtenerPlanVigenteDeportista(Long deportistaId) {
        return planSemanalRepo
            .findFirstByDeportistas_IdUsuarioAndEstadoIgnoreCaseOrderByIdDesc(deportistaId, "VALIDO")
            .map(this::convertirPlanParaDeportista);
    }

    private PlanDeportistaResponseDTO convertirPlanParaDeportista(PlanDeportivo plan) {
        PlanDeportistaResponseDTO respuesta = new PlanDeportistaResponseDTO();
        respuesta.setIdPlan(plan.getId());
        respuesta.setIdEntrenador(plan.getEntrenadorId());
        respuesta.setEstado(plan.getEstado());

        List<PlanDeportistaResponseDTO.RutinaPlanDTO> rutinas = new ArrayList<>();
        for (Rutina rutina : rutinaService.obtenerRutinasPorPlan(plan.getId())) {
            PlanDeportistaResponseDTO.RutinaPlanDTO rutinaDTO =
                new PlanDeportistaResponseDTO.RutinaPlanDTO();
            rutinaDTO.setIdRutina(rutina.getSesionId());
            rutinaDTO.setDia(rutina.getDia());
            rutinaDTO.setTipo(rutina.getTipo());

            List<PlanDeportistaResponseDTO.EjercicioPlanDTO> ejercicios = rutina.getEjercicios()
                .stream()
                .sorted(Comparator.comparing(Ejercicio::getNombre, String.CASE_INSENSITIVE_ORDER))
                .map(this::convertirEjercicioParaDeportista)
                .toList();
            rutinaDTO.setEjercicios(ejercicios);
            rutinas.add(rutinaDTO);
        }

        respuesta.setRutinas(rutinas);
        return respuesta;
    }

    private PlanDeportistaResponseDTO.EjercicioPlanDTO convertirEjercicioParaDeportista(
        Ejercicio ejercicio
    ) {
        PlanDeportistaResponseDTO.EjercicioPlanDTO ejercicioDTO =
            new PlanDeportistaResponseDTO.EjercicioPlanDTO();
        ejercicioDTO.setIdEjercicio(ejercicio.getIdEjercicio());
        ejercicioDTO.setNombre(ejercicio.getNombre());
        ejercicioDTO.setDescripcion(ejercicio.getDescripcion());
        ejercicioDTO.setTipo(ejercicio.getTipo());
        ejercicioDTO.setSeries(ejercicio.getSeries());
        ejercicioDTO.setRepeticiones(ejercicio.getRepeticiones());
        ejercicioDTO.setDuracionMinutos(ejercicio.getDuracionMinutos());
        ejercicioDTO.setDuracionSegundos(ejercicio.getDuracionSegundos());
        ejercicioDTO.setEquipoNecesario(ejercicio.getEquipoNecesario());
        return ejercicioDTO;
    }
    


   

    
}
