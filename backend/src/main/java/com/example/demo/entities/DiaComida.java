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

    @Column(name = "idDiaAlimenticio")
    private int idDiaAlimenticio;

    @Column(name = "idComida")
    private int idComida;
}
