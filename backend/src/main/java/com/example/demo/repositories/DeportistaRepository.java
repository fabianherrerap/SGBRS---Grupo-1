package com.example.demo.repositories;

import com.example.demo.entities.Deportista;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;


public interface DeportistaRepository extends JpaRepository<Deportista, Long> {

    List<Deportista> findByNutricionista_IdUsuario(
            Long idNutricionista
    );

    long countByNutricionista_IdUsuario(
            Long idNutricionista
    );

}
