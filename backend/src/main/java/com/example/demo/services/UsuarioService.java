package com.example.demo.services;

import com.example.demo.dto.RegistroRequestDTO;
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

    @Transactional(readOnly = true) // Optimiza consultas de lectura al decirle a Hibernate y a la BD que solo es readOnly y que no va a modificar nada.
    public List<Usuario> encontrarTodosUsuarios(){
        return usuarioRepo.findAll();
    }

    @Transactional(readOnly = true)
    public Optional<Usuario> encontrarUsuarioPorId(Long idUsuario){
        return usuarioRepo.findById(idUsuario);
    }

    @Transactional
    public String registrarUsuario(RegistroRequestDTO request) {
        // Se verifica que el correo no exista
        if (usuarioRepo.findByCorreo(request.getCorreo()).isPresent()) {
            throw new RuntimeException("Ese correo ya existe.");
        }

        // Se crea la entidad
        Usuario nuevoUsuario = new Usuario();
        nuevoUsuario.setNombreUsuario(request.getNombre());
        nuevoUsuario.setCorreo(request.getCorreo());

        // Se encripta la contraseña antes de guardarla
        String contrasenaEncriptada = passwordEncoder.encode(request.getContrasena());
        nuevoUsuario.setContrasena(contrasenaEncriptada);

        // Se guarda el nuevo usuario dentro de la BD
        usuarioRepo.save(nuevoUsuario);

        return "Usuario registrado con éxito";
    }

    @Transactional // En caso de error, hace rollback (se devuelve al punto inicial) y borra todo lo que se hizo hasta el error.
    public void eliminarUsuario(Long idUsuario){
        usuarioRepo.deleteById(idUsuario);
    }
}
