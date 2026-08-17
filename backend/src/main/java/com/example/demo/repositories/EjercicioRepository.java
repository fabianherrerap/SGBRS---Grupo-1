package com.example.demo.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.entities.Ejercicio;
import java.util.List;
import org.springframework.stereotype.Repository;

@Repository
public interface EjercicioRepository extends JpaRepository<Ejercicio, Long> {
    //filtrar por Lesiones
    List<Ejercicio> findByLesion(String lesion);

    
    
}
