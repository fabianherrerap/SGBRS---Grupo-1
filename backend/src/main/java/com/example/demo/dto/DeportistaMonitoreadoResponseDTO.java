package com.example.demo.dto;


import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class DeportistaMonitoreadoResponseDTO {

    private Long idUsuario;
    private String nombreUsuario;
    private String apellidoUsuario;
    private Integer edad;
    private String sexo;
    private Float altura;
    private Float pesoKg;
    private String nivelFisico;
    private Long idNutricionista;
}
