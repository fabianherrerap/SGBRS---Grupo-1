package com.example.demo.services;

import com.example.demo.dto.RegisterRequestDTO;
import com.example.demo.entities.Deportista;
import com.example.demo.entities.Entrenador;
import com.example.demo.entities.Nutricionista;
import com.example.demo.entities.Usuario;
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
    private final NutricionistaService nutricionistaService;
    private final EntrenadorService entrenadorService;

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
            case "deportista" -> new Deportista();
            case "entrenador" -> new Entrenador();
            case "nutricionista" -> new Nutricionista();
            default -> throw new IllegalArgumentException("Rol inválido para autoregistro");
        };

        nuevoUsuario.setNombreUsuario(request.getNombre());
        nuevoUsuario.setApellidoUsuario(request.getApellido());
        nuevoUsuario.setCorreo(request.getCorreo());
        nuevoUsuario.setContrasena(passwordEncoder.encode(request.getContrasena()));
        nuevoUsuario.setEstado(true);

        Usuario usuarioGuardado = usuarioRepo.save(nuevoUsuario);

        //aqui se cambio para asignar el nutri o etrenador al registrar un deportista
        if (usuarioGuardado instanceof Deportista deportistaGuardado) {
            nutricionistaService.asignarNutricionistaAutomaticamente(
                    deportistaGuardado.getIdUsuario()
            );
            entrenadorService.asignarEntrenadorAutomaticamente(
                    deportistaGuardado.getIdUsuario()
            );
        }

        return "Usuario registrado con éxito";


    }


}
