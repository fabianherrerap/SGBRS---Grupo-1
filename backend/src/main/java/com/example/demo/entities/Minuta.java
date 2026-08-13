package com.example.demo.entities;


import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDate;

@Data
@Entity
@Table(name = "Minuta")
public class Minuta {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "idMinuta")
    private int idMinuta;

    @ManyToOne
    @JoinColumn(name = "idNutricionista", referencedColumnName = "idUsuario ")
    private int idNutricionista;

    @Column(name = "fechaInicio")
    private LocalDate fechaInicio;

    @Column(name = "fechaFin")
    private LocalDate fechaFin;

    @Column(name = "estado", length = 10)
    private String estado;
}
