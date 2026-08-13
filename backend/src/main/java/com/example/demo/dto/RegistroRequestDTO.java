package com.example.demo.dto;

import lombok.Data;

@Data
public class RegistroRequestDTO {
    private String nombre;
    private String correo;
    private String contrasena;
}