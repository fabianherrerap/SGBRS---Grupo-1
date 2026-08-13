package com.example.demo.entities;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "Dia_alimenticio")
public class DiaAlimenticio {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "idDiaAlimenticio")
    private int idDiaAlimenticio;

    @Column(name = "diaSemana", length = 10)
    private String diaSemana;

    @Column(name = "caloriasTotales")
    private Float caloriasTotales;

}
