package com.example.demo.repositories;

import com.example.demo.entities.Valoracion;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.domain.Limit; 

import java.util.List;

public interface ValoracionRepository extends JpaRepository<Valoracion, Long> {

    List<Valoracion> findByDeportistaIdOrderByFechaDesc(Long deportistaId, Limit limit);
    
    
}
