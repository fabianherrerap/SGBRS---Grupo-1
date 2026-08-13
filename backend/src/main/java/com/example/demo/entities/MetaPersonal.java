package com.example.demo.entities;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDate;

@Data
@Entity
@Table(name = "MetaPersonal")
public class MetaPersonal {
    @Id
    @Column(name = "nroMeta")
    private int nroMeta;

    @ManyToOne
    @JoinColumn(name = "idDeportista", referencedColumnName = "idUsuario")
    private Deportista idDeportista;

    @Column(name = "tipoMeta",length = 10)
    private String tipoMeta;

    @Column(name = "pesoIdeal")
    private Float pesoIdeal;

    @Column(name = "porcentajeGrasaObejtivo")
    private Float porcentajeGrasaObejtivo;

    @Column(name = "fechaInicio")
    private LocalDate fechaInicio;

    @Column(name = "fechaFin")
    private LocalDate fechaFin;

    @Column(name = "estadoMeta", length = 10)
    private String estadoMeta;
}
