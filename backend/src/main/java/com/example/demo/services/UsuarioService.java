package com.example.demo.services;

import com.example.demo.dto.RegisterRequestDTO;
import com.example.demo.entities.Deportista;
import com.example.demo.entities.Entrenador;
import com.example.demo.entities.Nutricionista;
import com.example.demo.entities.Usuario;
import com.example.demo.repositories.EntrenadorRepository;
import com.example.demo.repositories.UsuarioRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor //Inyecta dependencias de tipo constructor.

public class UsuarioService {
    private final UsuarioRepository usuarioRepo; // Inyeccion de dependencia por tipo constructor.
    private final PasswordEncoder passwordEncoder;

    @Transactional(readOnly = true) // Optimiza consultas de lectura al decirle a Hibernate y a la BD que solo es readOnly y que no va a modificar nada.
    public List<Usuario> encontrarTodosUsuarios(){
        return usuarioRepo.findAll();
    }

    @Transactional(readOnly = true)
    public Optional<Usuario> encontrarUsuarioPorId(Long idUsuario){
        return usuarioRepo.findById(idUsuario);
    }

    @Transactional
    public String registrar(RegisterRequestDTO request) {
        if (usuarioRepo.findByCorreo(request.getCorreo()).isPresent()) {
            throw new RuntimeException("Ese correo ya existe.");
        }

        Usuario nuevoUsuario = switch (request.getRol()) {
            case "Deportista" -> new Deportista();
            case "Entrenador" -> new Entrenador();
            case "Nutricionista" -> new Nutricionista();
            default -> throw new IllegalArgumentException("Rol inválido para autoregistro");
        };

        nuevoUsuario.setNombreUsuario(request.getNombre());
        nuevoUsuario.setApellidoUsuario(request.getApellido());
        nuevoUsuario.setCorreo(request.getCorreo());
        nuevoUsuario.setContrasena(passwordEncoder.encode(request.getContrasena()));

        usuarioRepo.save(nuevoUsuario);
        return "Usuario registrado con éxito";
    }

    @Transactional // En caso de error, hace rollback (se devuelve al punto inicial) y borra todo lo que se hizo hasta el error.
    public void eliminarUsuario(Long idUsuario){
        usuarioRepo.deleteById(idUsuario);
    }
}
