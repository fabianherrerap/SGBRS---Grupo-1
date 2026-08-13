package com.example.demo.entities;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "MinutaDia")
public class MinutaDia {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "idMinutaDia")
    private int idMinutaDia;

    @Column(name = "idMinuta")
    private int idMinuta;

    @Column(name = "idDiaAlimenticio")
    private int idDiaAlimenticio;

}
