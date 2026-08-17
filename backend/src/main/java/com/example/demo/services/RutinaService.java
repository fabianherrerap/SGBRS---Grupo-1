package com.example.demo.services;

import org.springframework.stereotype.Service;
import com.example.demo.repositories.RutinaRepository;
import com.example.demo.entities.Rutina;
import com.example.demo.entities.Ejercicio;

import java.util.List;
@Service
public class RutinaService {
    
    private final RutinaRepository rutinaRepo;
    private final EjercicioService ejercicioService;
    
    public RutinaService(RutinaRepository rutinaRepo, EjercicioService ejercicioService) {
        this.rutinaRepo = rutinaRepo;
        this.ejercicioService = ejercicioService;
      
    }
    
    /**
     * Guardar rutina
     * @param rutina
     */
    public void guardarRutina(Rutina rutina) {
        rutinaRepo.save(rutina);
    }
    
    public void eliminarRutina(Long id) {
        rutinaRepo.deleteById(id);
    }
    
    public List<Rutina> obtenerRutinas() {
        return rutinaRepo.findAll();
    }

    public List<Rutina> obtenerRutinasPorPlan(Long idPlan) {
        return rutinaRepo.findByPlanDeportivo_Id(idPlan);
    }
    
    public Rutina obtenerRutina(Long id) {
        return rutinaRepo.findById(id).orElse(null);
    }
    
    public void actualizarRutina(Rutina rutina) {
        rutinaRepo.save(rutina);
    }
    
    /**
     * Obtener duracion de la rutina
     * @param id
     * @return Duracion (segundos)
     */
    public Integer obtenerDuracionRutina(Long id){
        Rutina rutina = rutinaRepo.findById(id).orElse(null);
        if(rutina == null){
            return 0;
        }else{
             Integer duracionEjercicio = 0;
            for (Ejercicio ejercicio : rutina.getEjercicios()) {
                duracionEjercicio += ejercicioService.obtenerDuracionTotalEnSegundos(ejercicio);
        
            }
            return duracionEjercicio;
        }
    }
       

}
