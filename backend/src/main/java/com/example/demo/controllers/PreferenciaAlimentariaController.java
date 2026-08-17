package com.example.demo.controllers;

import org.springframework.security.core.userdetails.UserDetails;
import com.example.demo.dto.PreferenciaAlimentariaDTO;
import com.example.demo.entities.PreferenciaAlimentaria;
import com.example.demo.services.PreferenciaAlimentariaService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/preferencias-alimentarias")
@CrossOrigin(origins = "http://localhost:5173")
public class PreferenciaAlimentariaController {

    //Indica que posee una preferencia alimentaria fija.
    private final PreferenciaAlimentariaService preferenciaAlimentariaService;

    //Constructor
    public PreferenciaAlimentariaController(
            PreferenciaAlimentariaService preferenciaAlimentariaService
    ){

        this.preferenciaAlimentariaService = preferenciaAlimentariaService;

    }

    @PostMapping
    public ResponseEntity<PreferenciaAlimentaria> registrar(
            @AuthenticationPrincipal UserDetails usuario,
            @RequestBody PreferenciaAlimentariaDTO dto
            ){

        PreferenciaAlimentaria preferencia = preferenciaAlimentariaService.registrarPreferenciaAlimentaria(usuario.getUsername(), dto);

        return ResponseEntity.ok(preferencia);

    }


}
