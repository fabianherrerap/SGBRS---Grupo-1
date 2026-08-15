package com.example.demo.repositories;

import com.example.demo.entities.PlanDeportivo;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
@Repository
public interface PlanDeportivoRepository extends JpaRepository<PlanDeportivo, Long> {

    // ver planes asignados a un deportista
    List<PlanDeportivo> findByDeportistas_IdUsuario(Long deportistaId);

    
    

    
}
