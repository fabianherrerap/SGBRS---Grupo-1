package com.example.demo.repositories;

import com.example.demo.entities.Valoracion;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.domain.Limit; 
import com.example.demo.entities.Deportista;
import org.springframework.stereotype.Repository;

import java.util.List;
@Repository
public interface ValoracionRepository extends JpaRepository<Valoracion, Long> {
    /**
     * Obtiene las 7 ultimas valoraciones de un deportista
     * @param UsuarioId
     * @return
     */
    List<Valoracion> findTop7ByDeportista_IdUsuarioOrderByFechaDesc( Long UsuarioId);
    
    
}
