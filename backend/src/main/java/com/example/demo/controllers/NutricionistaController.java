package com.example.demo.controllers;

import com.example.demo.entities.Nutricionista;
import com.example.demo.services.NutricionistaService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("api/nutricionistas")
@RequiredArgsConstructor
public class NutricionistaController {
    public final NutricionistaService nutriService;

    @GetMapping
    public ResponseEntity<List<Nutricionista>> encontrarTodosNutricionistas() {
        return ResponseEntity.ok(nutriService.encontrarTodosNutricionistas());
    }

    @GetMapping("/{idNutricionista}")
    public ResponseEntity<Nutricionista> encontrarNutricionistaPorId(@PathVariable Long idNutricionista) {
        Optional<Nutricionista> nutriEncontrado = nutriService.encontrarNutricionistaPorId(idNutricionista);

        if(nutriEncontrado.isPresent()){  //Verifica si nutriEncontrado tiene algo dentro
            return ResponseEntity.ok(nutriEncontrado.get());
        }
        return ResponseEntity.notFound().build();
    }
}
