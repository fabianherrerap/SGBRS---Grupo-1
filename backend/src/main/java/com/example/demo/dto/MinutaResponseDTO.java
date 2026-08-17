package com.example.demo.dto;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor
public class MinutaResponseDTO {
    private Long idMinuta;
    private Long idNutricionista;
    private Long idDeportista;
    private LocalDate fechaInicio;
    private LocalDate fechaFin;
    private String estado;
    private List<DiaAlimenticioResponseDTO> dias;
    private String nombre;
    private Boolean esPlantilla;
}
