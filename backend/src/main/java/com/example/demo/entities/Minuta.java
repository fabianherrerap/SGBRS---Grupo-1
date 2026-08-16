package com.example.demo.entities;


import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "Minuta")
public class Minuta {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "idMinuta")
    private Long idMinuta;

    @ManyToOne
    @JoinColumn(name = "idNutricionista", nullable = false)
    private Nutricionista nutricionista;

    @ManyToOne
    @JoinColumn(name = "idDeportista", nullable = true)
    private Deportista deportista;


    @Column(name = "fechaInicio")
    private LocalDate fechaInicio;

    @Column(name = "fechaFin")
    private LocalDate fechaFin;

    @Column(name = "estado", length = 10)
    private String estado;

    @Column(name = "nombre", length = 80)
    private String nombre;

    @Column(name = "esPlantilla", nullable = false)
    private Boolean esPlantilla = false;
}
