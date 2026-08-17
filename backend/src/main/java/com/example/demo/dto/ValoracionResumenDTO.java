package com.example.demo.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class ValoracionResumenDTO {
    private Long idValoracion;
    private int puntuacion;
    private String comentario;
    private String fecha;
    private Long rutinaId;
}
