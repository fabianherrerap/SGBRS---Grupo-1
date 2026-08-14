package com.example.demo.controllers;

import com.example.demo.dto.LoginRequestDTO;
import com.example.demo.dto.LoginResponseDTO;
import com.example.demo.dto.RegisterRequestDTO;
import com.example.demo.services.AuthService;
import com.example.demo.services.UsuarioService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {
    private final AuthService authService;
    private final UsuarioService usuarioService;

    // Metodo que responde peticiones POST que llegan al endpoint del login.
    @PostMapping("/login")
    public ResponseEntity<LoginResponseDTO> login(@RequestBody LoginRequestDTO request) { // Se mapean a los atributos de LoginRequestDTO los campos correo y contraseña. ResponseEntity es el tipo de retorno.
        LoginResponseDTO respuesta = authService.login(request); // Se ejecuta el metodo login en AuthService. Debería devolver el token (en el LoginResponseDTO).
        return ResponseEntity.ok(respuesta); // Se devuelve el token con un codigo de estado 200 (ok) en formato JSON.
    }

    // @RequestBody: Toma el cuerpo (body) de la peticion HTTP entrante que viene en formato JSON y lo convierte en un objeto java para poder trabajar en él.
    @PostMapping("/registro")
    public ResponseEntity<String> registrar(@RequestBody RegisterRequestDTO request) {
        String mensaje = usuarioService.registrar(request);
        return ResponseEntity.ok(mensaje);
    }

}
