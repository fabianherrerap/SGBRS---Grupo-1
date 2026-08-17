package com.example.demo.id;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import lombok.Data;

import java.io.Serializable;

//Clase id de la preferencia alimentaria.
//Permite crear una Primary key compuesta para la entidad en la bd y relacionarla en la clase.
@Embeddable
@Data
public class idPreferenciaAlimentaria implements Serializable {

    //Crea columna en la base de datos con el nro de preferencia y el id del usuario.
    @Column(name = "nroPreferencia")
    private Integer nroPreferencia;

    @Column(name = "id_usuario")
    private Long idUsuario;

}
