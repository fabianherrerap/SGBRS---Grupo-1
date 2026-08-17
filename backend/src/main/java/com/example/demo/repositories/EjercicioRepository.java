package com.example.demo.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.example.demo.entities.Ejercicio;
import java.util.List;
import org.springframework.stereotype.Repository;

@Repository
public interface EjercicioRepository extends JpaRepository<Ejercicio, Long> {
    //filtrar por Lesiones
    List<Ejercicio> findByLesion(String lesion);

    boolean existsByNombreIgnoreCase(String nombre);

    @Query("""
            SELECT e
            FROM Ejercicio e
            WHERE e.lesion IS NULL
               OR TRIM(e.lesion) = ''
               OR LOWER(e.lesion) = LOWER(:lesion)
            ORDER BY e.nombre
            """)
    List<Ejercicio> findCompatiblesConLesion(@Param("lesion") String lesion);

    
    
}
