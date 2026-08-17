package com.example.demo.dto;

import lombok.Data;

//Clase que permite transmitir datos entre frontend, controllador y services.
@Data
public class PreferenciaAlimentariaDTO {

    //Establece los tipos de datos que el controllador deberia recibir y transformar para mandar al service.
    private String preferencia;

    private String alimento;

    private String descripcion;

}
