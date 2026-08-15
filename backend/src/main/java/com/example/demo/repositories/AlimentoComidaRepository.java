package com.example.demo.repositories;

import com.example.demo.entities.Alimento;
import com.example.demo.entities.AlimentoComida;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AlimentoComidaRepository extends JpaRepository<AlimentoComida, Integer> {
}
