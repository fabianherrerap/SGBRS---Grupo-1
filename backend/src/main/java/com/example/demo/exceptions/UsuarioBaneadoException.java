package com.example.demo.exceptions;

public class UsuarioBaneadoException extends RuntimeException {

    public UsuarioBaneadoException() {
        super("La cuenta está baneada");
    }
}
