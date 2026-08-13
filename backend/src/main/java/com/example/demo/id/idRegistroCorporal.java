package com.example.demo.id;

import jakarta.persistence.Embeddable;
import lombok.Data;

import java.io.Serializable;

@Embeddable
@Data

public class idRegistroCorporal implements Serializable {

    private Integer nroRegistro;

    private Long idUsuario;

}
