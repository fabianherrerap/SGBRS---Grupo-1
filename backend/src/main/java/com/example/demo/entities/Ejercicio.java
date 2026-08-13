package com.example.demo.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Entity
@NoArgsConstructor
@AllArgsConstructor
@Table(name ="ejercicio")
public class Ejercicio {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_ejercicio")
    private Long idEjercicio;

    @Column(name = "nombre", length = 20, nullable = false)
    private String nombre;

    @Column(name = "musculo_principal", length = 20, nullable = false)
    private String musculoPrincipal;

    @Column(name = "dificultad", length = 20, nullable = false)
    private String dificultad;

    @Column(name = "calorias_estimadas", nullable = false)
    private Integer caloriasEstimadas;

    //Fase BETA solo un LINK
    @Column(name = "link_apoyo", length = 500)
    private String linkApoyo;

}
