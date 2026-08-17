package com.example.demo.controllers;

import com.example.demo.dto.ValoracionRequestDTO;
import com.example.demo.dto.ValoracionResumenDTO;
import com.example.demo.services.ValoracionService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/valoraciones")
@RequiredArgsConstructor
public class ValoracionController {
    private final ValoracionService valoracionService;

    @PostMapping
    public ResponseEntity<ValoracionResumenDTO> crearValoracion(
            @RequestBody ValoracionRequestDTO request,
            Authentication authentication) {
        return ResponseEntity.status(HttpStatus.CREATED)
            .body(valoracionService.crearValoracion(authentication.getName(), request));
    }
}
