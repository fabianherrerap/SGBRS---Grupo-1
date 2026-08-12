package com.example.demo.services;

import com.example.demo.entities.Usuario;
import com.example.demo.repositories.UsuarioRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor //Inyecta dependencias de tipo constructor.

public class UsuarioService {
    private final UsuarioRepository usuarioRepo; // Inyeccion de dependencia por tipo constructor.

    @Transactional(readOnly = true) // Optimiza consultas de lectura al decirle a Hibernate y a la BD que solo es readOnly y que no va a modificar nada.
    public List<Usuario> encontrarTodosUsuarios(){
        return usuarioRepo.findAll();
    }

    @Transactional(readOnly = true)
    public Optional<Usuario> encontrarUsuarioPorId(Long idUsuario){
        return usuarioRepo.findById(idUsuario);
    }

    @Transactional // En caso de error, hace rollback (se devuelve al punto inicial) y borra todo lo que se hizo hasta el error.
    public void eliminarUsuario(Long idUsuario){
        usuarioRepo.deleteById(idUsuario);
    }
}
