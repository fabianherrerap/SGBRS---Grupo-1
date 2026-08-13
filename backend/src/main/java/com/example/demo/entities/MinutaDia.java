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


    @ManyToOne
    @JoinColumn(name = "idMinuta", nullable = false)
    private Minuta minuta;


    @ManyToOne
    @JoinColumn(name = "idDiaAlimenticio", nullable = false)
    private DiaAlimenticio diaAlimenticio;

}
