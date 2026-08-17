package com.example.demo.dto;

import lombok.Data;

import java.util.Set;

@Data
public class DeportistaPerfilUpdateDTO {
    private String nombreUsuario;
    private String apellidoUsuario;
    private Integer edad;
    private String sexo;
    private Float altura;
    private Float pesoKg;
    private String nivelFisico;
    private Set<Long> idsLimitaciones;
    private MetaPersonalDTO metaPersonal;
}
