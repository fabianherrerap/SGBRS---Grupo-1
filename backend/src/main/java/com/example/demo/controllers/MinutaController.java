package com.example.demo.controllers;


import com.example.demo.dto.MinutaRequestDTO;
import com.example.demo.dto.MinutaResponseDTO;
import com.example.demo.entities.Minuta;
import com.example.demo.services.MinutaService;
import org.springframework.web.bind.annotation.DeleteMapping;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.demo.dto.MinutaUpdateDTO;
import org.springframework.web.bind.annotation.PutMapping;

import java.util.List;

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


    @GetMapping("/deportista/{idDeportista}")
    public ResponseEntity<List<MinutaResponseDTO>>
    obtenerMinutasPorDeportista(
            @PathVariable Long idDeportista
    ) {
        List<MinutaResponseDTO> minutas =
                minutaService.obtenerMinutasPorDeportista(
                        idDeportista
                );

        return ResponseEntity.ok(minutas);
    }



    @PutMapping("/{idMinuta}")
    public ResponseEntity<MinutaResponseDTO> actualizarMinuta(
            @PathVariable Long idMinuta,
            @RequestBody MinutaUpdateDTO datos
    ) {
        MinutaResponseDTO minutaActualizada =
                minutaService.actualizarMinuta(idMinuta, datos);

        return ResponseEntity.ok(minutaActualizada);
    }

    @DeleteMapping("/{idMinuta}")
    public ResponseEntity<Void> eliminarMinuta(
            @PathVariable Long idMinuta
    ) {
        minutaService.eliminarMinuta(idMinuta);

        return ResponseEntity.noContent().build();
    }


    @GetMapping("/nutricionista/{idNutricionista}")
    public ResponseEntity<List<MinutaResponseDTO>>
    obtenerMinutasPorNutricionista(
            @PathVariable Long idNutricionista
    ) {
        List<MinutaResponseDTO> minutas =
                minutaService.obtenerMinutasPorNutricionista(
                        idNutricionista
                );

        return ResponseEntity.ok(minutas);
    }

}
