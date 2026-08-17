package com.example.demo.services;
import org.springframework.stereotype.Service;
import com.example.demo.repositories.EjercicioRepository;
import com.example.demo.entities.Ejercicio;
import java.util.List;
import java.util.Comparator;


@Service
public class EjercicioService {
    private final EjercicioRepository ejercicioRepo;
    

    public EjercicioService(EjercicioRepository ejercicioRepo) {
        this.ejercicioRepo = ejercicioRepo;
        
    }

    // filtro de ejercicios por lesión

    /**
     * Obtiene todos los ejercicios filtrados por lesión
     * @param lesion (String)
     * @return List<Ejercicio>
     */
    public List<Ejercicio> obtenerEjerciciosPorLesion(String lesion) {
        if (lesion == null || lesion.trim().isEmpty()) {
            return ejercicioRepo.findAll().stream()
                    .sorted(Comparator.comparing(Ejercicio::getNombre, String.CASE_INSENSITIVE_ORDER))
                    .toList(); // Devuelve todos si no hay lesión
        }
        // Incluye los ejercicios generales y los creados específicamente
        // para la lesión del deportista.
        return ejercicioRepo.findCompatiblesConLesion(lesion.trim());
    }

    /**
     * Obtiene la duración total en segundos de un ejercicio
     * @param ejercicio (Ejercicio)
     * @return Integer retorna la duración total en segundos
     */
    public Integer obtenerDuracionTotalEnSegundos(Ejercicio ejercicio) {
        if (ejercicio == null) {
            return 0;
        }

        Integer minutos = (ejercicio.getDuracionMinutos() != null) ? ejercicio.getDuracionMinutos() : 0;
        Integer segundos = (ejercicio.getDuracionSegundos() != null) ? ejercicio.getDuracionSegundos() : 0;
        
        return (minutos * 60) + segundos;
    }

    


}

