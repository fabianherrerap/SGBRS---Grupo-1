package com.example.demo.dto;


import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
public class AsignarPlantillaRequestDTO {

    private Long idDeportista;
    private LocalDate fechaInicio;
    private LocalDate fechaFin;

}
