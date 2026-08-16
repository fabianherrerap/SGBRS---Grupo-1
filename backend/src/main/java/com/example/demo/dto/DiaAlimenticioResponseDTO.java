package com.example.demo.dto;


import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@NoArgsConstructor
public class DiaAlimenticioResponseDTO {

    private int idDiaAlimenticio;
    private String diaSemana;
    private Float caloriasTotales;
    private List<ComidaResponseDTO> comidas;
}
