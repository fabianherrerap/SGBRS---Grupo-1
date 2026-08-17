package com.example.demo.repositories;

import com.example.demo.entities.Rutina;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface RutinaRepository extends JpaRepository<Rutina, Long> {

    // Obtiene las últimas 25 rutinas asignadas al deportista autenticado
    List<Rutina> findTop25ByPlanDeportivo_Deportistas_CorreoOrderBySesionIdDesc(String correo);

    // Obtiene todas las rutinas pertenecientes a un plan deportivo
    List<Rutina> findByPlanDeportivo_Id(Long idPlan);
}