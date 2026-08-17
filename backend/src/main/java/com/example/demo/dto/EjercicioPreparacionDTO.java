package com.example.demo.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class EjercicioPreparacionDTO {
    private Long idEjercicio;
    private String nombre;
    private String descripcion;
    private String tipo;
    private String lesion;
    private Integer series;
    private Integer repeticiones;
    private Integer duracionMinutos;
    private Integer duracionSegundos;
    private String equipoNecesario;
}
