package com.example.demo.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
// Clase DTO que define los datos que se devuelven despues de un login exitoso. Se devuelve el token.
public class LoginResponseDTO {
    private String token;
    private String rol;
    //agregue esto fabian
    private Long idUsuario;
}
