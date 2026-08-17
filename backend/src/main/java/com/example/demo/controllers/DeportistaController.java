package com.example.demo.controllers;

import com.example.demo.dto.DatosDeportistaRequestDTO;
import com.example.demo.entities.Deportista;
import com.example.demo.dto.LimitacionPreparacionDTO;
import com.example.demo.dto.RutinaRecienteDTO;
import com.example.demo.services.DeportistaService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.List;

@RestController
@RequestMapping("api/deportistas")
@RequiredArgsConstructor
public class DeportistaController {
    private final DeportistaService deportistaService;

    @PostMapping("/datos-fisicos")
    public ResponseEntity<Deportista> guardarDatosFisicos(
            @RequestBody DatosDeportistaRequestDTO request,
            Authentication authentication) {

        String correo = authentication.getName(); // el correo viene del JWT ya autenticado
        Deportista actualizado = deportistaService.actualizarDatosFisicos(correo, request);
        return ResponseEntity.ok(actualizado);
    }
    /**
     * Obtiene las limitaciones asignadas al deportista autenticado
     * @param authentication
     * @return {@link LimitacionPreparacionDTO}
     */
    @GetMapping("/me/limitaciones")
    public List<LimitacionPreparacionDTO> obtenerMisLimitaciones(Authentication authentication) {
        return deportistaService.obtenerLimitaciones(authentication.getName());
    }
    /**
     * Asigna una limitación al deportista autenticado
     * @param idLimitacion
     * @param authentication
     * @return {@link ResponseEntity}
     */
    @PostMapping("/me/limitaciones/{idLimitacion}")
    public ResponseEntity<Void> asignarLimitacion(
            @PathVariable Long idLimitacion,
            Authentication authentication) {
        deportistaService.asignarLimitacion(authentication.getName(), idLimitacion);
        return ResponseEntity.noContent().build();
    }

    /**
     * Quita una limitación al deportista autenticado
     * @param idLimitacion
     * @param authentication
     * @return {@link ResponseEntity}
     */
    @DeleteMapping("/me/limitaciones/{idLimitacion}")
    public ResponseEntity<Void> quitarLimitacion(
            @PathVariable Long idLimitacion,
            Authentication authentication) {
        deportistaService.quitarLimitacion(authentication.getName(), idLimitacion);
        return ResponseEntity.noContent().build();
    }
    /**
     * Obtiene las rutinas recientes del deportista autenticado
     * @param authentication
     * @return  {@link RutinaRecienteDTO}
     */
    @GetMapping("/me/rutinas-recientes")
    public List<RutinaRecienteDTO> obtenerRutinasRecientes(Authentication authentication) {
        return deportistaService.obtenerRutinasRecientes(authentication.getName());
    }
}
