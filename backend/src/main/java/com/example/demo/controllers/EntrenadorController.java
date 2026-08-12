package com.example.demo.controllers;

import com.example.demo.services.EntrenadorService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("api/entrenadores")
@RequiredArgsConstructor
public class EntrenadorController {
    public final EntrenadorService entrenadorService;
}
