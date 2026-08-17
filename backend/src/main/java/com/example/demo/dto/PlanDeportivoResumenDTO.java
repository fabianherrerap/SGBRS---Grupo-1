package com.example.demo.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class PlanDeportivoResumenDTO {
    private Long id;
    private Long entrenadorId;
    private String estado;
}
