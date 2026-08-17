package com.example.demo.controllers;

import com.example.demo.dto.DatosDeportistaRequestDTO;
import com.example.demo.dto.DeportistaPerfilResponseDTO;
import com.example.demo.dto.DeportistaPerfilUpdateDTO;
import com.example.demo.dto.LimitacionPreparacionDTO;
import com.example.demo.dto.RutinaRecienteDTO;
import com.example.demo.entities.Deportista;
import com.example.demo.services.DeportistaService;

import lombok.RequiredArgsConstructor;

import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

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
        Deportista actualizado =
                deportistaService.actualizarDatosFisicos(correo, request);

        return ResponseEntity.ok(actualizado);
    }

    // Obtiene las limitaciones asignadas al deportista autenticado
    @GetMapping("/me/limitaciones")
    public List<LimitacionPreparacionDTO> obtenerMisLimitaciones(
            Authentication authentication) {

        return deportistaService.obtenerLimitaciones(
                obtenerCorreo(authentication)
        );
    }

    // Reemplaza/asigna la limitación seleccionada por el deportista
    @PostMapping("/me/limitaciones/{idLimitacion}")
    public ResponseEntity<Void> asignarLimitacion(
            @PathVariable Long idLimitacion,
            Authentication authentication) {

        deportistaService.asignarLimitacion(
                obtenerCorreo(authentication),
                idLimitacion
        );

        return ResponseEntity.noContent().build();
    }

    // Quita una limitación del deportista autenticado
    @DeleteMapping("/me/limitaciones/{idLimitacion}")
    public ResponseEntity<Void> quitarLimitacion(
            @PathVariable Long idLimitacion,
            Authentication authentication) {

        deportistaService.quitarLimitacion(
                obtenerCorreo(authentication),
                idLimitacion
        );

        return ResponseEntity.noContent().build();
    }

    // Obtiene las últimas 25 rutinas asignadas al deportista
    @GetMapping("/me/rutinas-recientes")
    public List<RutinaRecienteDTO> obtenerRutinasRecientes(
            Authentication authentication) {

        return deportistaService.obtenerRutinasRecientes(
                obtenerCorreo(authentication)
        );
    }

    private String obtenerCorreo(Authentication authentication) {
        if (authentication == null || !authentication.isAuthenticated()) {
            throw new IllegalStateException(
                    "El deportista debe iniciar sesión"
            );
        }

        return authentication.getName();
    }
}