package com.example.demo.entities;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.PrimaryKeyJoinColumn;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

@Data
@EqualsAndHashCode(callSuper = true)
@NoArgsConstructor
@AllArgsConstructor
@PrimaryKeyJoinColumn(name = "id_usuario")
@Table(name = "deportistas")
@Entity

public class Deportista extends Usuario{
    @Column(name = "edad")
    private int edad;

    @Column(name = "sexo")
    private String sexo;

    @Column(name = "altura")
    private float altura;

    @Column(name = "peso_kg")
    private float pesoKG;

    @Column(name = "nivel_fisico")
    private String nivelFisico;

    @Column(name = "racha_actual")
    private int rachaActual;
}
