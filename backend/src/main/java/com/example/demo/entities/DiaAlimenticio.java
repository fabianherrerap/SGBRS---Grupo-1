package com.example.demo.entities;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Data
@Entity
@Table(name = "Dia_alimenticio")
public class DiaAlimenticio {
    @Id
    @Column(name = "idDiaAlimenticio")
    private int idDiaAlimenticio;

    @Column(name = "diaSemana", length = 10)
    private String diaSemana;

    @Column(name = "caloriasTotales")
    private Float caloriasTotales;

}
