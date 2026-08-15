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

    @ManyToOne
    @JoinColumn(name = "idComida", nullable = false)
    private Comida comida;

    @ManyToOne
    @JoinColumn(name = "idAlimento", nullable = false)
    private Alimento alimento;

}
