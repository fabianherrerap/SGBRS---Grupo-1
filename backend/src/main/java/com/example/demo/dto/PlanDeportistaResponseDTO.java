package com.example.demo.dto;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor
public class PlanDeportistaResponseDTO {

    private Long idPlan;
    private Long idEntrenador;
    private String estado;
    private List<RutinaPlanDTO> rutinas = new ArrayList<>();

    @Getter
    @Setter
    @NoArgsConstructor
    public static class RutinaPlanDTO {
        private Long idRutina;
        private String dia;
        private String tipo;
        private List<EjercicioPlanDTO> ejercicios = new ArrayList<>();
    }

    @Getter
    @Setter
    @NoArgsConstructor
    public static class EjercicioPlanDTO {
        private Long idEjercicio;
        private String nombre;
        private String descripcion;
        private String tipo;
        private Integer series;
        private Integer repeticiones;
        private Integer duracionMinutos;
        private Integer duracionSegundos;
        private String equipoNecesario;
    }
}
