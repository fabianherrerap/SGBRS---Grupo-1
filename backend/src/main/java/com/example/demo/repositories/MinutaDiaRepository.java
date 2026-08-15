package com.example.demo.repositories;

import com.example.demo.entities.MinutaDia;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;


// Guarda la conexión entre una minuta y un días alimenticios.
//
// info:
// {
//   "idMinuta": 1,
//   "idDiaAlimenticio": 3
// }
@Repository
public interface MinutaDiaRepository extends JpaRepository<MinutaDia, Integer> {
}
