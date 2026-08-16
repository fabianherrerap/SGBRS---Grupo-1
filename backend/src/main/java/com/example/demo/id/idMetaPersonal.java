package com.example.demo.id;

import jakarta.persistence.Embeddable;
import lombok.Data;

import java.io.Serializable;

@Embeddable
@Data

public class idMetaPersonal implements Serializable {

    private Integer nroMetaPersonal;

    private Long idUsuario;

}
