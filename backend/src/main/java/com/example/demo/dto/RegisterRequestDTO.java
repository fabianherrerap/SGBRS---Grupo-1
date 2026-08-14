package com.example.demo.dto;

import lombok.Data;

@Data
// Clase DTO que define los datos necesarios para crear un usuario nuevo.
public class RegisterRequestDTO {
    private String nombre;
    private String apellido;
    private String correo;
    private String contrasena;
    private String rol;
}