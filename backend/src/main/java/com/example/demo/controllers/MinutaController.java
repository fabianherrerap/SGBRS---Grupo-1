package com.example.demo.controllers;


import com.example.demo.dto.MinutaRequestDTO;
import com.example.demo.entities.Minuta;
import com.example.demo.services.MinutaService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/minutas")
@RequiredArgsConstructor
public class MinutaController {

    private final MinutaService minutaService;

    @PostMapping
    public ResponseEntity<Minuta> crearMinuta(
            @RequestBody MinutaRequestDTO datos
    ) {
        Minuta minutaCreada = minutaService.crearMinuta(datos);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(minutaCreada);
    }



}
