package com.example.demo.dto;


import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@NoArgsConstructor
public class PlantillaMinutaRequestDTO {

    private Long idNutricionista;
    private String nombre;
    private List<DiaAlimenticioRequestDTO> dias;


}
