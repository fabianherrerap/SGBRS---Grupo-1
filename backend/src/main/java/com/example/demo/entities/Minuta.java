package com.example.demo.entities;


import jakarta.persistence.*;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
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
    @JoinColumn(name = "idDeportista", nullable = false)
    private Deportista deportista;


    @Column(name = "fechaInicio")
    private LocalDate fechaInicio;

    @Column(name = "fechaFin")
    private LocalDate fechaFin;

    @Column(name = "estado", length = 10)
    private String estado;
}
