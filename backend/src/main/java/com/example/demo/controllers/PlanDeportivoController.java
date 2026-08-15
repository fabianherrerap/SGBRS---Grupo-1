package com.example.demo.controllers; 

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.example.demo.services.PlanDeportivoService;
import com.example.demo.dto.PlanDeportivoreqDTO;
import com.example.demo.dto.PlanDeportivoPreparacionDTO;
import java.util.Map;

@CrossOrigin(origins = "*") // Permite el acceso desde cualquier origen
@RestController
@RequestMapping("/api/planes-deportivos")
public class PlanDeportivoController{

    private final PlanDeportivoService planDeportivoserv;

    // Inyección por constructor (Buena práctica en Spring)
    public PlanDeportivoController(PlanDeportivoService planDeportivoserv) {
        this.planDeportivoserv = planDeportivoserv;
    }

    /**
     * PANTALLA 1: Obtener información previa del deportista para la preparación.
     * GET /api/planes-deportivos/preparacion/{deportistaId}
     */
    @GetMapping("/preparacion/{deportistaId}")
    public ResponseEntity<PlanDeportivoPreparacionDTO> obtenerDatosPreparacion(@PathVariable Long deportistaId) {
        var datos = planDeportivoserv.obtenerDatosFichaDeportista(deportistaId);
        return ResponseEntity.ok(datos);
    }

    /**
     * PANTALLA 2: Guardar el plan semanal definitivo con sus 5 variantes.
     * POST /api/planes-deportivos
     */
    @PostMapping
    public ResponseEntity<Map<String, Object>> crearPlanSemanal(@RequestBody PlanDeportivoreqDTO request) {
        planDeportivoserv.generarYAsignarPlan(request);
        
        return ResponseEntity.status(HttpStatus.CREATED).body(Map.of(
            "mensaje", "Planes semanales creados y asignados correctamente"
        ));
    }
}