package com.example.demo.dto;

import lombok.Data;

@Data
// Clase DTO que recibe los datos en el endpoint de login. Solo es necesario el correo y la contraseña.
public class LoginRequestDTO {
    private String correo;
    private String contrasena;
    private String rol;
}
