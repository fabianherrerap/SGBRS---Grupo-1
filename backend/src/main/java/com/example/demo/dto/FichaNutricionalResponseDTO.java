package com.example.demo.dto;

import lombok.Data;

import java.util.List;

@Data
public class FichaNutricionalResponseDTO {

    private Long idDeportista;
    private String nombreUsuario;
    private String apellidoUsuario;

    private List<PreferenciaAlimentariaDTO> preferencias;
    private List<LimitacionDTO> limitaciones;

    private MetaPersonalDTO metaPersonal;
    private RegistroCorporalDTO ultimoRegistroCorporal;
}