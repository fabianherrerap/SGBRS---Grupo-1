package com.example.demo.repositories;

import com.example.demo.entities.Alimento;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;



// Permite buscar y guardar alimentos con su información nutricional.
//
// info:
// {
//   "idAlimento": 4,
//   "nombreAlimento": "Avena",
//   "calorias": 389,
//   "proteinas": 16.9,
//   "carbohidratos": 66.3,
//   "grasas": 6.9
// }
@Repository
public interface AlimentoRepository extends JpaRepository<Alimento, Long> {
}
