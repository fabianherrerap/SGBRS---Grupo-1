package com.example.demo.services;
import org.springframework.beans.factory.annotation.Autowired;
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


import java.util.List;

@Service
public class PlanDeportivoService {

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
    public PlanDeportivoPreparacionDTO obtenerDatosFichaDeportista(Long deportistaId) {
        // 1. Obtener datos clave del deportista
        Deportista infoDeportista = deportistaServ.sobtenerPerfilPorId(deportistaId);
        
        // 2. Buscar historial de planes semanales anteriores
        List <PlanDeportivo> historialPlanes = planSemanalRepo.findByDeportistas_IdUsuario(deportistaId);
        
        // 3. RF: Obtener las últimas valoraciones de rutinas (se solicitan las últimas 7)
        List <Valoracion> valoracionesRecientes = valoracionServ.obtenerUltimasValoraciones(deportistaId);
        
        // 4. RF: Filtrar de forma automática el catálogo de ejercicios según las restricciones del deportista
        Limitacion lesion = infoDeportista.getLesion();
        String filtroLesion = lesion != null ? lesion.getDescripcion() : null;
        List<Ejercicio> ejerciciosFiltrados = ejercicioServ.obtenerEjerciciosPorLesion(filtroLesion);

        // Construimos el DTO contenedor para enviarlo ordenado al Frontend
       // Creamos el DTO vacío usando el constructor sin parámetros
        PlanDeportivoPreparacionDTO dto = new PlanDeportivoPreparacionDTO();

        //Le asignamos cada lista y objeto de forma individual
        dto.setInfoDeportista(infoDeportista);
        dto.setHistorialPlanes(historialPlanes);
        dto.setValoracionesRecientes(valoracionesRecientes);
        dto.setEjerciciosFiltrados(ejerciciosFiltrados);

        // Retornamos el DTO completamente lleno
        return dto;
    }



    /**
     * Método de Soporte Interno (Sin versión de controlador)
     * Valida que las 5 variantes cumplan estrictamente las reglas en el Backend.
     */
    private void validarReglasVariantes(RutinaDTO rutinasdto) {
        // Validar que se envíen exactamente 5 variantes
        if (rutinasdto == null || rutinasdto.getRutinas().size() != 5) {
            throw new IllegalArgumentException("El plan debe contener exactamente 5 variantes de rutinas.");
        }

        // Validar regla de "Día ocupado": Máximo 30 minutos por rutina
        // Validar regla de "Intensidad baja": Contener ejercicios de meditación o estiramiento
        List <Rutina> rutinas = rutinasdto.getRutinas();
        Integer limite =30*60;
        for ( Rutina rutina : rutinas){
            if ("OCUPADO".equalsIgnoreCase(rutina.getTipo()) && rutinaService.obtenerDuracionRutina(rutina.getSesionId()) > limite) {
                throw new IllegalArgumentException("Las rutinas para días ocupados no pueden superar los 30 minutos.");
            }
            if ("INTENSIDAD BAJA".equalsIgnoreCase(rutina.getTipo())) {
                for (Ejercicio ejercicio : rutina.getEjercicios()) {
                    String tipo = ejercicio.getTipo();
                    if ("MEDITACION".equalsIgnoreCase(tipo) == false && "ESTIRAMIENTO".equalsIgnoreCase(tipo) == false) {
                        throw new IllegalArgumentException("Las rutinas de intensidad baja deben contener ejercicios de meditación o estiramiento.");

                    }  
                        
                }
            }

        }

        
    }




    /**
     * PANTALLA 2: Generar y asignar plan de entrenamiento
     * @param request (PlanDeportivoreqDTO)
     */
    @Transactional
    public void generarYAsignarPlan(PlanDeportivoreqDTO request) {
        // Ejecutar validación interna de las reglas de negocio del caso de uso
        validarReglasVariantes(request.getRutinas());

        // Mapear el DTO a la entidad de persistencia (JPA/Hibernate)
        PlanDeportivo nuevoPlan = new PlanDeportivo();
        nuevoPlan.setEntrenadorId(request.getEntrenadorId());
        nuevoPlan.setEstado("VALIDO");
        // buscar Deportista
        Deportista deportista = deportistaServ.sobtenerPerfilPorId(request.getDeportistaId());
        // guardar deportista en la lista de deportistas que pertenecen al plan
        nuevoPlan.getDeportistas().add(deportista); 
        // El repositorio guarda el plan y sus rutinas hijas en cascada
        // en cacscada se guardan las rutinas hijas
        for (Rutina rutina : request.getRutinas().getRutinas()) {
            rutina.setPlanDeportivo(nuevoPlan);
            rutinaService.guardarRutina(rutina);
            
        }

        planSemanalRepo.save(nuevoPlan);
        

    }
    


   

    
}
