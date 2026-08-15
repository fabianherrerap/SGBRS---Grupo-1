package com.example.demo.dto;


import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor
public class MinutaRequestDTO {

    private Long idNutricionista;
    private Long idDeportista;
    private LocalDate fechaInicio;
    private LocalDate fechaFin;
    private String estado;
    private List<DiaAlimenticioRequestDTO> dias;

}
