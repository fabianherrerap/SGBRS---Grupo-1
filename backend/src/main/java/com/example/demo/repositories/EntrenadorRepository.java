package com.example.demo.repositories;


import com.example.demo.entities.Entrenador;
import com.example.demo.entities.Nutricionista;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
import java.util.List;

public interface EntrenadorRepository extends JpaRepository<Entrenador, Long> {
    Long countByEstado(boolean estado);
    List<Entrenador> findByEstado(boolean estado);
}
