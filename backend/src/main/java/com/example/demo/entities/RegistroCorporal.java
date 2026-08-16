package com.example.demo.entities;


import com.example.demo.id.idRegistroCorporal;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "registro_corporal")
@Entity

public class RegistroCorporal {

    @EmbeddedId
    private idRegistroCorporal id;

    @ManyToOne
    @MapsId("idUsuario")
    @JoinColumn(name = "id_usuario")
    private Deportista deportista;

    @Column(name = "fecha_registro")
    private LocalDate fechaRegistroCorporal;

    @Column(name = "peso")
    private Float peso;

    @Column(name = "altura")
    private Float altura;

    @Column(name = "IMC")
    private Float imc;

    @Column(name = "porcentaje_grasa")
    private Float porcentajeGrasa;

    @Column(name = "masa_muscular")
    private Float masaMuscular;

    @Column(name = "cintura")
    private Float cintura;

}
