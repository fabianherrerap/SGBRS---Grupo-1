package com.example.demo.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import lombok.ToString;

import java.util.Set;

import com.fasterxml.jackson.annotation.JsonIgnore;

import java.util.HashSet;

import java.time.LocalDate;

// Los @ son anotaciones, le dicen a spring como debe comportarse una clase, atributo o metodo.
// @Data: Herramienta de Lombok (librería). Genera getters, setters, constructor, etc.
// @NoArgsConstructor: Genera automáticamente un constructor vacío (sin parámetros).
// @AllArgsConstructor: Genera automáticamente un constructor con todos los parámetros de la clase.
// @Table: Define el nombre de la tabla en la base de datos
// @Inheritance(strategy = InheritanceType.JOINED):Indica que cada clase de la jerarquía (padre e hijas) tendrá su propia
//                                                 tabla independiente en la base de datos, conectadas entre sí mediante llaves foráneas.
//                                                 Inheritance le dice a Hibernate como mapear una herencia en java.
// @Entity: Le dice a spring y a Hibernate (framework que funciona como puente entre la BD y el backend) que la clase
//          es una entidad en la base de datos
// @Id: Marca un atributo como la PK de la tabla
// @GeneratedValue: Indica que la base de datos debe generar el valor de @Id de forma automatica.
// @Column: Crea una columna en la tabla de la base de datos.

// Cambiar @Data por @getter y @setter para evitar complicaciones.

@Data
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "valoraciones")
@Entity

public class Valoracion{

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_valoracion")
    private Long idValoracion;
    @Column(name = "puntuacion")
    private int puntuacion;
    @Column(name = "comentario")
    private String comentario;
    @Column(name = "fecha")
    private LocalDate fecha;

    // Muchas valoraciones pueden ser escritas por un solo deportista
    @ManyToOne
    @JoinColumn(name = "id_usuario") 
    @JsonIgnore
    @EqualsAndHashCode.Exclude
    @ToString.Exclude
    private Deportista deportista; 

    // Muchas valoraciones pueden ir a una sola rutina
    @ManyToOne
    @JoinColumn(name = "id_rutina")
    @EqualsAndHashCode.Exclude
    @ToString.Exclude
    private Rutina rutina;
}
