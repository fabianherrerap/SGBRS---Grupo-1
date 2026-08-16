package com.example.demo.repositories;

import com.example.demo.entities.Deportista;
import com.example.demo.entities.Nutricionista;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;


public interface DeportistaRepository extends JpaRepository<Deportista, Long> {
    Long countByEstado(boolean estado);
    List<Deportista> findByEstado(boolean estado);


}
