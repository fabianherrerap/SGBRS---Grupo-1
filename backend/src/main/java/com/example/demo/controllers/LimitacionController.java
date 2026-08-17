package com.example.demo.controllers;

import com.example.demo.dto.LimitacionPreparacionDTO;
import com.example.demo.services.LimitacionService;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/limitaciones")
@RequiredArgsConstructor
public class LimitacionController {
    private final LimitacionService limitacionService;

    /**
     * Obtiene el catalogo de limitaciones
     * @return
     */
    @GetMapping
    public List<LimitacionPreparacionDTO> listarLimitaciones() {
        return limitacionService.listarCatalogo();
    }
}
