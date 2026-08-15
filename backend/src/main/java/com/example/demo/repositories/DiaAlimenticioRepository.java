package com.example.demo.repositories;

import com.example.demo.entities.DiaAlimenticio;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

// Guarda cada día alimenticio que forma parte de una minuta.
//
// info:
// {
//   "diaSemana": "Lunes",
//   "caloriasTotales": 2100
// }
@Repository
public interface DiaAlimenticioRepository extends JpaRepository<DiaAlimenticio, Integer> {
}
