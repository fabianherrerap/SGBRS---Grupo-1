package com.example.demo.controllers;

import com.example.demo.dto.RegisterRequestDTO;
import com.example.demo.entities.Usuario;
import com.example.demo.services.UsuarioService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

// @RestController: Define que la clase es un controlador web que recibe peticiones HTTP y retorna los datos
//                  en formato JSON.
// @RequestMapping("api/nutricionistas"): Asocia o mapea direcciones URL con una clase o metodos
//                                       específicos de un controlador.

// Cada endpoint hace referencia a un metodo, en la mayoría de casos.
@RestController
@RequestMapping("/api/usuarios")
@RequiredArgsConstructor
public class UsuarioController {
    private final UsuarioService usuarioService;

    @GetMapping
    public ResponseEntity<List<Usuario>> encontrarTodosUsuarios() {
        return ResponseEntity.ok(usuarioService.encontrarTodosUsuarios());
    }

    @GetMapping("/prueba")
    public ResponseEntity<String> pruebaSeguridad() {
        return ResponseEntity.ok("¡Felicidades! Atravesaste la seguridad de Spring Boot.");
    }

}
