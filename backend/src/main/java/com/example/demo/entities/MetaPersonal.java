package com.example.demo.entities;

import com.example.demo.id.idMetaPersonal;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "MetaPersonal")
@Entity

public class MetaPersonal {

    @EmbeddedId
    private idMetaPersonal id;

    @ManyToOne
    @MapsId("idUsuario")
    @JoinColumn(name = "id_usuario")
    private Deportista deportista;

    @Column(name = "tipoMeta",length = 10)
    private String tipoMeta;

    @Column(name = "pesoIdeal")
    private Float pesoIdeal;

    @Column(name = "porcentajeGrasaObjetivo")
    private Float porcentajeGrasaObjetivo;

    @Column(name = "fechaInicio", nullable = false)
    private LocalDate fechaInicio;

    @Column(name = "fechaFin")
    private LocalDate fechaFin;

    @Column(name = "estadoMeta", length = 10)
    private String estadoMeta;

}
