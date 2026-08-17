package com.example.demo.controllers;

import com.example.demo.dto.DeportistaMonitoreadoResponseDTO;
import com.example.demo.entities.Nutricionista;
import com.example.demo.services.NutricionistaService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.example.demo.dto.FichaNutricionalResponseDTO;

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



    @GetMapping("/{idNutricionista}/deportistas")
    public ResponseEntity<List<DeportistaMonitoreadoResponseDTO>>
    obtenerDeportistasMonitoreados(
            @PathVariable Long idNutricionista
    ) {
        return ResponseEntity.ok(
                nutriService.obtenerDeportistasMonitoreados(
                        idNutricionista
                )
        );
    }

    @PostMapping("/asignar-automaticamente/{idDeportista}")
    public ResponseEntity<DeportistaMonitoreadoResponseDTO>
    asignarNutricionistaAutomaticamente(
            @PathVariable Long idDeportista
    ) {
        return ResponseEntity.ok(
                nutriService.asignarNutricionistaAutomaticamente(
                        idDeportista
                )
        );
    }


    @GetMapping(
            "/{idNutricionista}/deportistas/{idDeportista}/ficha"
    )
    public ResponseEntity<FichaNutricionalResponseDTO>
    obtenerFichaNutricional(
            @PathVariable Long idNutricionista,
            @PathVariable Long idDeportista
    ) {
        return ResponseEntity.ok(
                nutriService.obtenerFichaNutricional(
                        idNutricionista,
                        idDeportista
                )
        );
    }

}
