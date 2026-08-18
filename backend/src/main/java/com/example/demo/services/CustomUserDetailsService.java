package com.example.demo.services;

import com.example.demo.entities.Usuario;
import com.example.demo.repositories.UsuarioRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
// Servicio personalizado que implementa UserDetailsService de Spring Security. Actúa como puente entre la BD y Spring Security.
public class CustomUserDetailsService implements UserDetailsService {
    private final UsuarioRepository usuarioRepo; // Repositorio para consultar la tabla de usuarios en la base de datos.

    // Busca y carga los datos de un usuario a partir de su identificador único. Metodo es invocado automáticamente por Spring Security durante el proceso de autenticación.
    @Override
    public UserDetails loadUserByUsername(String correo) throws UsernameNotFoundException {
        // Consulta el usuario en la base de datos. Si no existe, detiene el flujo lanzando la excepcion requerida por Spring.
        Usuario usuario = usuarioRepo.findByCorreo(correo)
                .orElseThrow(() -> new UsernameNotFoundException("Usuario no encontrado"));

        // Determina el rol segun la clase concreta de la entidad (ej: Deportista = ROLE_DEPORTISTA).
        String rol = "ROLE_" + usuario.getClass().getSimpleName().toUpperCase();

        // Empaqueta los datos en la implementación estandar "User" de Spring Security:
        return new User(
                usuario.getCorreo(),
                usuario.getContrasena(),
                usuario.isEstado(),
                true,
                true,
                true,
                List.of(new SimpleGrantedAuthority(rol)) // Lista de autoridades/roles asignados al usuario
        );
    }
}