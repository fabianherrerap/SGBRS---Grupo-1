package com.example.demo.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class DatosDeportistaRequestDTO {
    private int edad;
    private String sexo;
    private float altura;
    private float pesoKg;
    private String nivelFisico;
}
