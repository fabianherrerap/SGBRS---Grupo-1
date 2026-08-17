package com.example.demo.dto;

import lombok.Data;

import java.util.List;

@Data
public class DeportistaPerfilResponseDTO {
    private Long idUsuario;
    private String nombreUsuario;
    private String apellidoUsuario;
    private String correo;
    private Integer edad;
    private String sexo;
    private Float altura;
    private Float pesoKg;
    private String nivelFisico;
    private Integer rachaActual;
    private List<LimitacionDTO> limitaciones;
    private List<LimitacionDTO> limitacionesDisponibles;
    private MetaPersonalDTO metaPersonal;
}
