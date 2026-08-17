package com.example.demo.services;

import com.example.demo.dto.LimitacionPreparacionDTO;
import org.springframework.stereotype.Service;
import com.example.demo.entities.Limitacion;
import com.example.demo.repositories.LimitacionRepository;
import com.example.demo.id.idLimitacion;
import java.util.Set;
import java.util.List;

@Service
public class LimitacionService {

    private final LimitacionRepository limitacionRepo;
    // tabla intermedia: deportista_limitacion
    public LimitacionService(LimitacionRepository limitacionRepo) {
        this.limitacionRepo = limitacionRepo;
    }

    public void eliminarLimitacion(Long id) {
        limitacionRepo.deleteById(id);
    }

    public Set<Limitacion> obtenerLimitacionesPorTipoYDeportista(Long deportistaId, String tipo) {
        return limitacionRepo.findLimitacionesByDeportistaIdAndTipo(deportistaId, tipo);
    }

    /**
     * Obtiene el catalogo de limitaciones
     * @return DTO (@see LimitacionPreparacionDTO)
     */
    public List<LimitacionPreparacionDTO> listarCatalogo() {
        return limitacionRepo.findAll().stream()
            .map(limitacion -> new LimitacionPreparacionDTO(
                limitacion.getIdLimitacion(), limitacion.getTipo(),
                limitacion.getDescripcion(), limitacion.getSeveridad()))
            .toList();
    }




    
    /**
     * Guarda o actualiza una limitación asociada a un deportista.
     * @param deportistaId
     * @param limitacion
     * @return 
     */
    public Limitacion guardarLimitacion(Long deportistaId, Limitacion limitacion) {
        
        //Validamos el objeto y si es de tipo "Lesion"
        if (limitacion != null && "Lesion".equals(limitacion.getTipo())) {
            Set<Limitacion> limitaciones = limitacionRepo.findLimitacionesByDeportistaIdAndTipo(deportistaId, "Lesion");
            
            if (!limitaciones.isEmpty()) {
                // Si ya existe una lesión, actualizamos la existente
                Limitacion limitacionExistente = limitaciones.iterator().next();
                limitacionExistente.setDescripcion(limitacion.getDescripcion());
                limitacionExistente.setSeveridad(limitacion.getSeveridad());
                
                return limitacionRepo.save(limitacionExistente);
            }
        }

        if (limitacion.getIdLimitacion() == null) {
            idLimitacion nuevoId = new idLimitacion();
            nuevoId.setIdUsuario(deportistaId); 
            
            // 3. Calculamos el siguiente número de limitación para este usuario específico
            // Buscamos todas las limitaciones actuales de este deportista
            Set<Limitacion> todasLasLimitaciones = limitacionRepo.findLimitacionesByDeportistaIdAndTipo(deportistaId, limitacion.getTipo());
            
            // El número será el total actual + 1 (si no tiene ninguna, empieza en 1)
            int siguienteNro = todasLasLimitaciones.size() + 1;
            nuevoId.setNroLimitacion(siguienteNro);
            
            // Inyectamos el ID compuesto completado en la entidad
            limitacion.setIdLimitacion(deportistaId);
        }

        //Si es una limitación nueva o de otro tipo, se guarda aquí
        // Nota: Asegúrate de asignarle el ID compuesto o la relación al objeto 'limitacion' antes de guardarlo si es nuevo
        return limitacionRepo.save(limitacion);
    }
}

