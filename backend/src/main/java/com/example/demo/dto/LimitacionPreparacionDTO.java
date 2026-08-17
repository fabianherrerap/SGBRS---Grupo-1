package com.example.demo.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class LimitacionPreparacionDTO {
    private Long idLimitacion;
    private String tipo;
    private String descripcion;
    private String severidad;
}
