package com.example.demo.services;

import com.example.demo.dto.LoginRequestDTO;
import com.example.demo.dto.LoginResponseDTO;
import com.example.demo.entities.Usuario;
import com.example.demo.repositories.UsuarioRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthService {
    private final UsuarioRepository usuarioRepo;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;

    public LoginResponseDTO login(LoginRequestDTO request) {

        Usuario usuario = usuarioRepo.findByCorreo(request.getCorreo())
                .orElseThrow(() -> new RuntimeException("El correo no está registrado"));

        if (!passwordEncoder.matches(request.getContrasena(), usuario.getContraseña())) {
            throw new RuntimeException("Contraseña incorrecta");
        }

        String tokenReal = jwtService.generarToken(usuario.getCorreo());
        return new LoginResponseDTO(tokenReal);
    }


}

