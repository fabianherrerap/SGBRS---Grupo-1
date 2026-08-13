package com.example.demo.repositories;

import com.example.demo.entities.Comida;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;


// Guarda una comida con su nombre y horario.
//
// info:
// {
//   "nombre": "Desayuno",
//   "horario": "08:00"
// }
@Repository
public interface ComidaRepository extends JpaRepository<Comida, Integer> {
}
