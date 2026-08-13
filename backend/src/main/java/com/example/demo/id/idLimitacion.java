package com.example.demo.id;

import jakarta.persistence.Embeddable;
import lombok.Data;

import java.io.Serializable;

@Embeddable
@Data

public class idLimitacion implements Serializable {

    private Integer nroLimitacion;

    private Long idUsuario;

}
