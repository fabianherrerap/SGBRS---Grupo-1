package com.example.demo.controllers;

import com.example.demo.dto.EstadisticasUsuariosDTO;
import com.example.demo.dto.UsuarioAdminDTO;
import com.example.demo.entities.Deportista;
import com.example.demo.entities.Entrenador;
import com.example.demo.entities.Nutricionista;
import com.example.demo.services.AdminService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/admin")
@RequiredArgsConstructor
public class AdminController {
    private final AdminService adminService;

    @GetMapping("/usuarios")
    public ResponseEntity<List<UsuarioAdminDTO>> obtenerUsuariosActivos() {
        return ResponseEntity.ok(adminService.obtenerUsuariosActivos());
    }


    @GetMapping("/deportistas/baneados")
    public ResponseEntity<List<UsuarioAdminDTO>> deportistasBan() {
        return ResponseEntity.ok(adminService.deportistasBan());
    }

    @GetMapping("/entrenadores/baneados")
    public ResponseEntity<List<UsuarioAdminDTO>> entrenadoresBan() {
        return ResponseEntity.ok(adminService.entrenadoresBan());
    }

    @GetMapping("/nutricionistas/baneados")
    public ResponseEntity<List<UsuarioAdminDTO>> nutricionistasBan() {
        return ResponseEntity.ok(adminService.nutricionistasBan());
    }

    @PatchMapping("/usuarios/{idUsuario}/banear")
    public ResponseEntity<Void> banearUsuario(@PathVariable Long idUsuario)
    {
        adminService.banearUsuario(idUsuario);
        return ResponseEntity.noContent().build();
    }

    @PatchMapping("/usuarios/{idUsuario}/desbanear")
    public ResponseEntity<Void> desbanearUsuario(@PathVariable Long idUsuario)
    {
        adminService.desbanearUsuario(idUsuario);
        return ResponseEntity.noContent().build();
    }

    @DeleteMapping("/usuarios/{idUsuario}")
    public  ResponseEntity<Void> eliminarUsuario(@PathVariable Long idUsuario)
    {
        adminService.eliminarUsuario(idUsuario);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/estadisticas")
    public ResponseEntity<EstadisticasUsuariosDTO> obtenerEstadisticas() {
        return ResponseEntity.ok(adminService.obtenerEstadisticasUsuarios());
    }
}
