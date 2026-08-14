package com.example.demo.dto;


import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalTime;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor
public class ComidaRequestDTO {

    private String nombre;
    private LocalTime horario;
    private List<Long> idsAlimentos;
}
