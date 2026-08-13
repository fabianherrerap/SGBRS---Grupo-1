package com.example.demo.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Entity
@NoArgsConstructor
@AllArgsConstructor
@Table(name ="rutina")
public class Rutina {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_rutina")
    private Long idRutina;

    @ManyToOne
    @JoinColumn(name = "id_plan", nullable = false)
    private PlanDeportivo planDeportivo;

    @Column(name = "nombre", length =  20, nullable = false)
    private String nombre;

    @Column(name = "tipo", length = 10,nullable = false)
    private String tipo;

    @Column(name = "duracion_estimada", nullable = false)
    private Integer duracionEstimada;

    //Definir estados
    @Column(name = "estado", length = 20, nullable = false)
    private String estado;
}
