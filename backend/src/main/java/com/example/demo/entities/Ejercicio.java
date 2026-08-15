package com.example.demo.entities;

import jakarta.persistence.*;

import lombok.NoArgsConstructor;
import java.util.HashSet;
import java.util.Set;

import com.fasterxml.jackson.annotation.JsonIgnore;

import lombok.Getter;
import lombok.Setter;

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


@Getter
@Setter
@NoArgsConstructor
@Table(name = "Ejercicio")
@Inheritance(strategy = InheritanceType.JOINED)
@Entity

public class Ejercicio{
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_ejercicio")
    private Long idEjercicio;

    @Column(name = "nombre", length = 50)
    private String nombre;

    @Column(name = "descripcion", length = 255)
    private String descripcion;

    @Column(name = "tipo", length = 50)
    private String tipo;

    // atributo "Lesion" para indicar si el ejercicio es apto para personas con lesiones específicas.
    @Column(name = "lesion", nullable = true)
    private String lesion;

    @Column(name = "series", nullable = true)
    private Integer series;    

    @Column(name = "repeticiones", nullable = true)
    private Integer repeticiones;

    @Column(name = "duracion_minutos", nullable = true)
    private Integer duracionMinutos;

    @Column(name = "duracion_segundos", nullable = true)
    private Integer duracionSegundos; 

    @Column(name = "equipo_necesario", length = 100, nullable = true)
    private String equipoNecesario;

    public Ejercicio(String nombre, String descripcion, String tipo, Integer series, Integer repeticiones, Integer duracionMinutos, Integer duracionSegundos, String equipoNecesario) {
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.tipo = tipo;
        this.series = series;
        this.repeticiones = repeticiones;
        this.duracionMinutos = duracionMinutos;
        this.duracionSegundos = duracionSegundos;
        this.equipoNecesario = equipoNecesario;
    }
    
    // se usa mappedby 
    @ManyToMany(mappedBy = "ejercicios")
    @JsonIgnore             
    private Set<Rutina> rutinas = new HashSet<>();
    

}
