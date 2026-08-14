package com.example.demo.repositories;

import com.example.demo.entities.DiaComida;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;


// Guarda la conexión entre un día alimenticio y una comida.
//
// info:
// {
//   "idDiaAlimenticio": 3,
//   "idComida": 5
// }
@Repository
public interface DiaComidaRepository extends JpaRepository<DiaComida, Integer> {
}
