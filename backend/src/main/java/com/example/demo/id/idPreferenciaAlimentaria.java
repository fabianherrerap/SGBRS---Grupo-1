package com.example.demo.id;

import jakarta.persistence.Embeddable;
import lombok.Data;

import java.io.Serializable;

@Embeddable
@Data

public class idPreferenciaAlimentaria implements Serializable {

    private Integer nroPreferencia;

    private Long idUsuario;

}
