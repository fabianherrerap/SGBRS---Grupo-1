package com.example.demo.repositories;

import com.example.demo.entities.PlanDeportivo;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;
@Repository
public interface PlanDeportivoRepository extends JpaRepository<PlanDeportivo, Long> {

    // ver planes asignados a un deportista
    List<PlanDeportivo> findByDeportistas_IdUsuario(Long deportistaId);

    Optional<PlanDeportivo> findFirstByDeportistas_IdUsuarioAndEstadoIgnoreCaseOrderByIdDesc(
        Long deportistaId,
        String estado
    );
    
}
