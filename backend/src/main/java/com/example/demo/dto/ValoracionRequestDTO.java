package com.example.demo.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ValoracionRequestDTO {
    private Long rutinaId;
    private int puntuacion;
    private String comentario;
}
