package com.example.demo.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class EstadisticasUsuariosDTO {
    private Long totalUsuarios;
    private Long usuariosBaneados;
    private Long deportistas;
    private Long entrenadores;
    private Long nutricionistas;
}
