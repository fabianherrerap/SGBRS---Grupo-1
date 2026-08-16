package com.example.demo.repositories;

import com.example.demo.entities.PlanDeportivo;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
public interface PlanDeportivoRepository extends JpaRepository<PlanDeportivo, Long> {

    // ver planes asignados a un deportista
    @Query("SELECT p FROM PlanDeportivo p JOIN p.deportistas d WHERE d.idUsuario = :deportistaId")
    List<PlanDeportivo> findByDeportistaId(
            @Param("deportistaId") Long deportistaId
    );

    
    

    
}
