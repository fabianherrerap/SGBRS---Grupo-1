package com.example.demo.repositories;
import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.entities.Limitacion;
import com.example.demo.id.idLimitacion;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.util.Set;

public interface LimitacionRepository extends JpaRepository<Limitacion, idLimitacion> {
    // Método para encontrar limitaciones por tipo de limitación asociado a un deportista
    @Query("SELECT l FROM Deportista d JOIN d.limitaciones l WHERE d.id = :id AND l.tipo = :tipo")
    Set<Limitacion> findLimitacionesByDeportistaIdAndTipo(@Param("id") Long id, @Param("tipo") String tipo);
    

}
