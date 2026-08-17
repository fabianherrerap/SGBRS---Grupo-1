package com.example.demo.services;
import org.springframework.stereotype.Service;
import com.example.demo.repositories.EjercicioRepository;
import com.example.demo.entities.Ejercicio;
import java.util.List;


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
            return ejercicioRepo.findAll(); // Devuelve todos si no hay lesión
        }
        return ejercicioRepo.findByLesion(lesion);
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

