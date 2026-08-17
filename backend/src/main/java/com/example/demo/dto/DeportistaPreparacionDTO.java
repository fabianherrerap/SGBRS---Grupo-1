package com.example.demo.dto;

import java.util.List;
import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class DeportistaPreparacionDTO {
    private Long idUsuario;
    private String nombreUsuario;
    private String apellidoUsuario;
    private int edad;
    private String sexo;
    private float altura;
    private float pesoKG;
    private String nivelFisico;
    private int rachaActual;
    private List<LimitacionPreparacionDTO> limitaciones;
    private LimitacionPreparacionDTO lesion;
}
