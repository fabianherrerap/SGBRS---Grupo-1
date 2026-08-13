package com.example.demo.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Entity
@NoArgsConstructor
@AllArgsConstructor
@Table(name ="ejercicio_rutina")

public class EjercicioRutina {

    @EmbeddedId
    private AsignacionEjercicioRutinaId id;
    @ManyToOne
    @MapsId("idRutina")
    @JoinColumn(name = "id_rutina", nullable = false)
    private Rutina rutina;


    @ManyToOne
    @MapsId("idEjercicio")
    @JoinColumn(name = "id_ejercicio", nullable = false)
    private Ejercicio ejercicio;

    @Column(name = "series", nullable = false)
    private Integer series;

    @Column(name = "repeticiones", nullable = false)
    private  Integer repeticiones;

    @Column(name = "descanso", nullable = false)
    private Integer descanso;

    @Column(name = "orden", nullable = false)
    private Integer orden;

    @Column(name = "duracion_estimada", nullable = false)
    private Integer duracionEstimada;


}
