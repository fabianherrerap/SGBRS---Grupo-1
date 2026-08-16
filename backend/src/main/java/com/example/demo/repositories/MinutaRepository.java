package com.example.demo.repositories;

import com.example.demo.entities.Minuta;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;



// Guarda la información de una minuta
//
// info:
// {
//   "idNutricionista": 1,
//   "idDeportista": 2,
//   "fechaInicio": "2026-08-14",
//   "fechaFin": "2026-08-20",
//   "estado": "ACTIVA"
// }
@Repository
public interface MinutaRepository extends JpaRepository<Minuta, Long> {

    List<Minuta> findByNutricionista_IdUsuario(Long idNutricionista);

    List<Minuta> findByDeportista_IdUsuario(Long idDeportista);

    List<Minuta>
    findByNutricionista_IdUsuarioAndEsPlantillaTrueAndNombreContainingIgnoreCase(
            Long idNutricionista,
            String nombre
    );

    List<Minuta>
    findByNutricionista_IdUsuarioAndEsPlantillaFalse(
            Long idNutricionista
    );

}
