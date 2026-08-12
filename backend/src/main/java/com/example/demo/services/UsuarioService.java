package com.example.demo.services;

import com.example.demo.entities.Usuario;
import com.example.demo.repositories.UsuarioRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor //Injecta dependencias de tipo constructor.

public class UsuarioService {
    private final UsuarioRepository usuarioRepository; // Inyeccion de dependencia por tipo constructor.

    @Transactional(readOnly = true) // En caso de error, hace rollback (se devuelve al punto inicial).
    public List<Usuario> find_all(){
        return usuarioRepository.findAll();
    }
}
