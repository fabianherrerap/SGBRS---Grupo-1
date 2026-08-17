package com.example.demo.controllers;

import com.example.demo.dto.DeportistaEntrenadorResponseDTO;
import com.example.demo.services.EntrenadorService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/entrenadores")
@RequiredArgsConstructor
public class EntrenadorController {
    private final EntrenadorService entrenadorService;

    @GetMapping("/{idEntrenador}/deportistas")
    public ResponseEntity<List<DeportistaEntrenadorResponseDTO>>
    obtenerDeportistasAsignados(
            @PathVariable Long idEntrenador
    ) {
        return ResponseEntity.ok(
                entrenadorService.obtenerDeportistasAsignados(idEntrenador)
        );
    }


}
