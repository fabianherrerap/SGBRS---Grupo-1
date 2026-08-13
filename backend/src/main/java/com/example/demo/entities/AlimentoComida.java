package com.example.demo.entities;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "AlimentoComida")
public class AlimentoComida {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "idAlimentoComida")
    private int idAlimentoComida;

    @Column(name = "idComida")
    private int idComida;

    @Column(name = "idAlimento")
    private int idAlimento;

}
