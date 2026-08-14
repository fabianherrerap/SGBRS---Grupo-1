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
    @JoinColumn(name = "id_nutricionista")
    private Nutricionista Nutricionista; // se cambia 'int' por 'Nutricionista' para relacionar con la entidad Nutricionista

    @Column(name = "fechaInicio")
    private LocalDate fechaInicio;

    @Column(name = "fechaFin")
    private LocalDate fechaFin;

    @Column(name = "estado", length = 10)
    private String estado;
}
