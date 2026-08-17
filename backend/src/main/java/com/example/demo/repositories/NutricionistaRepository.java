package com.example.demo.repositories;

import com.example.demo.entities.Nutricionista;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;


import java.util.List;

@Repository
public interface NutricionistaRepository extends JpaRepository<Nutricionista, Long> {
    Long countByEstado(boolean estado);
    List<Nutricionista> findByEstado(boolean estado);
}
