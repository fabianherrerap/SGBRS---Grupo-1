package com.example.demo.repositories;

import com.example.demo.entities.Deportista;
import com.example.demo.entities.Nutricionista;
import com.example.demo.entities.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface DeportistaRepository extends JpaRepository<Deportista, Long> {

    List<Deportista> findByNutricionista_IdUsuario(
            Long idNutricionista
    );

    Long countByEstado(boolean estado);
    List<Deportista> findByEstado(boolean estado);
    Optional<Deportista> findByCorreo(String correo);


    long countByNutricionista_IdUsuario(
            Long idNutricionista
    );

    List<Deportista> findByEntrenador_IdUsuario(
            Long idEntrenador
    );

    long countByEntrenador_IdUsuario(
            Long idEntrenador
    );

}
