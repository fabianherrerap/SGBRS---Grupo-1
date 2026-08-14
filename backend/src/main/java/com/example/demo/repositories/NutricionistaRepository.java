package com.example.demo.repositories;

import com.example.demo.entities.Nutricionista;
import org.springframework.data.jpa.repository.JpaRepository;


public interface NutricionistaRepository extends JpaRepository<Nutricionista, Long> {
}
