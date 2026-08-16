package com.example.demo.repositories;

import com.example.demo.entities.Deportista;
import com.example.demo.entities.Nutricionista;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;


public interface DeportistaRepository extends JpaRepository<Deportista, Long> {

    List<Deportista> findByNutricionista_IdUsuario(
            Long idNutricionista
    );

    Long countByEstado(boolean estado);
    List<Deportista> findByEstado(boolean estado);


    long countByNutricionista_IdUsuario(
            Long idNutricionista
    );

}
