package com.example.demo.entities;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "DiaComida")
public class DiaComida {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "idDiaComida")
    private int idDiaComida;

    @ManyToOne
    @JoinColumn(name = "idDiaAlimenticio", nullable = false)
    private DiaAlimenticio diaAlimenticio;


    @ManyToOne
    @JoinColumn (name = "idComida", nullable = false)
    private Comida comida;
}
