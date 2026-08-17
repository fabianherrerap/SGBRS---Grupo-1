package com.example.demo.dto;

public record UsuarioAdminDTO(
        Long idUsuario,
        String nombreUsuario,
        String apellidoUsuario,
        String correoUsuario,
        String rol
) {
}