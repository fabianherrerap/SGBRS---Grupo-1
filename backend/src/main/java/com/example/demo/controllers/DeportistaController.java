package com.example.demo.controllers;

import com.example.demo.dto.DatosDeportistaRequestDTO;
import com.example.demo.dto.DeportistaPerfilResponseDTO;
import com.example.demo.dto.DeportistaPerfilUpdateDTO;
import com.example.demo.entities.Deportista;
import com.example.demo.services.DeportistaService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("api/deportistas")
@RequiredArgsConstructor
public class DeportistaController {
    private final DeportistaService deportistaService;

    @GetMapping("/perfil")
    public ResponseEntity<DeportistaPerfilResponseDTO> obtenerPerfil(
            Authentication authentication
    ) {
        return ResponseEntity.ok(
                deportistaService.obtenerPerfil(obtenerCorreo(authentication))
        );
    }

    @PutMapping("/perfil")
    public ResponseEntity<DeportistaPerfilResponseDTO> actualizarPerfil(
            @RequestBody DeportistaPerfilUpdateDTO datos,
            Authentication authentication
    ) {
        return ResponseEntity.ok(
                deportistaService.actualizarPerfil(
                        obtenerCorreo(authentication),
                        datos
                )
        );
    }

    @PostMapping("/datos-fisicos")
    public ResponseEntity<Deportista> guardarDatosFisicos(
            @RequestBody DatosDeportistaRequestDTO request,
            Authentication authentication) {

        String correo = obtenerCorreo(authentication);
        Deportista actualizado = deportistaService.actualizarDatosFisicos(correo, request);
        return ResponseEntity.ok(actualizado);
    }

    private String obtenerCorreo(Authentication authentication) {
        if (authentication == null || !authentication.isAuthenticated()) {
            throw new IllegalStateException("El deportista debe iniciar sesión");
        }
        return authentication.getName();
    }
}
