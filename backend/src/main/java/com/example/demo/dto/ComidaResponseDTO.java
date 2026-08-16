package com.example.demo.dto;


import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalTime;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor
public class ComidaResponseDTO {

    private int idComida;
    private String nombre;
    private LocalTime horario;
    private List<AlimentoResponseDTO> alimentos;
}
