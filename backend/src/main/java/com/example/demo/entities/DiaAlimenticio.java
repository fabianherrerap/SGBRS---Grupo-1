package com.example.demo.entities;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

@Data
@Table(name = "dia_alimenticio")
@NoArgsConstructor
@AllArgsConstructor
@Entity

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
