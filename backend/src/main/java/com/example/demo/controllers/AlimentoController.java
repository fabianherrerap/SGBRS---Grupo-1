package com.example.demo.controllers;


import com.example.demo.entities.Alimento;
import com.example.demo.services.AlimentoService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/alimentos")
@RequiredArgsConstructor
public class AlimentoController {

    private final AlimentoService alimentoService;

    @GetMapping
    public ResponseEntity<List<Alimento>> listarAlimentos() {
        return ResponseEntity.ok(
                alimentoService.listarAlimentos()
        );
    }

}
