package com.example.demo.dto;


import lombok.Data;
import java.time.LocalDate;

//Uiliza data para generar automaticamente los getters y setters de la clase
@Data
public class RegistroCorporalDTO {

    private LocalDate fechaRegistroCorporal;

    private Float peso;

    private Float altura;

    private Float imc;

    private Float porcentajeGrasa;

    private Float masaMuscular;

    private Float cintura;

}
