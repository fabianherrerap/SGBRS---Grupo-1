package com.example.demo.entities;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalTime;

@Data
@Entity
@Table(name = "Comida")
public class Comida {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "idComida")
    private int idComida;

    @Column(name = "nombre", length = 30)
    private String nombre;

    @Column(name = "horario")
    private LocalTime horario;
}
