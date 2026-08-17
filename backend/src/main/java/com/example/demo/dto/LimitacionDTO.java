package com.example.demo.dto;

import lombok.Data;

@Data
public class LimitacionDTO {

    private Long idLimitacion;
    private String tipo;
    private String descripcion;
    private String severidad;
}
