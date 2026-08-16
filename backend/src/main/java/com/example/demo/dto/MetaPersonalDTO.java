package com.example.demo.dto;


import lombok.Data;

import java.time.LocalDate;

@Data
public class MetaPersonalDTO {

    private String tipoMeta;

    private Float pesoIdeal;

    private Float porcentajeGrasaObjetivo;

    private LocalDate fechaInicio;

    private LocalDate fechaFin;

    private String estadoMeta;

}
