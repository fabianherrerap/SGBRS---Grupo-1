package com.example.demo.services;

import com.example.demo.dto.LoginRequestDTO;
import com.example.demo.dto.LoginResponseDTO;
import com.example.demo.entities.Usuario;
import com.example.demo.exceptions.UsuarioBaneadoException;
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

    // Recibe un login request y devuelve un login response
    public LoginResponseDTO login(LoginRequestDTO request) {

        // Busca al usuario por correo en la base de datos. Puede que no exista (Optional). Puede ser cualquier tipo de usuario (por la herencia).
        Usuario usuario = usuarioRepo.findByCorreo(request.getCorreo())
                .orElseThrow(() -> new RuntimeException("El correo no está registrado"));

        if (!usuario.isEstado()) {
            throw new UsuarioBaneadoException();
        }

        // Verifica si la contraseña (al encriptarla) coincide con la de la base de datos (encriptada). True si coinciden.
        if (!passwordEncoder.matches(request.getContrasena(), usuario.getContrasena())) {
            throw new RuntimeException("Contraseña incorrecta");
        }

        String rolReal = usuario.getClass().getSimpleName().toLowerCase();

        if (!rolReal.equals(request.getRol())) {
            throw new RuntimeException("El rol seleccionado no coincide con tu cuenta");
        }

        // Si el correo y contraseña existen, le pide a JwtService que cree el token JWT de acceso. Luego retorna el token generado
        // en LoginResponseDTO.
        String tokenReal = jwtService.generarToken(usuario.getCorreo());
        //tambien esto fabian, solo agregue el atributo
        return new LoginResponseDTO(
                tokenReal,
                rolReal,
                usuario.getIdUsuario()
        );
    }


}

