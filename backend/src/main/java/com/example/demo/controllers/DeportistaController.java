package com.example.demo.controllers;

import com.example.demo.dto.DatosDeportistaRequestDTO;
import com.example.demo.entities.Deportista;
import com.example.demo.services.DeportistaService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("api/deportistas")
@RequiredArgsConstructor
public class DeportistaController {
    private final DeportistaService deportistaService;

    @PostMapping("/datos-fisicos")
    public ResponseEntity<Deportista> guardarDatosFisicos(
            @RequestBody DatosDeportistaRequestDTO request,
            Authentication authentication) {

        String correo = authentication.getName(); // el correo viene del JWT ya autenticado
        Deportista actualizado = deportistaService.actualizarDatosFisicos(correo, request);
        return ResponseEntity.ok(actualizado);
    }
}
