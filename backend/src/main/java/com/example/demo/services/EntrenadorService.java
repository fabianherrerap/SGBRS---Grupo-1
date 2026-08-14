package com.example.demo.services;

import com.example.demo.entities.Entrenador;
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
@RequiredArgsConstructor
public class EntrenadorService {
    public final EntrenadorRepository entrenadorRepo;
    private final PasswordEncoder passwordEncoder;
    private final UsuarioService usuarioService;

    @Transactional(readOnly = true)
    public List<Entrenador> encontrarTodosEntrenadores(){
        return entrenadorRepo.findAll();
    }

    @Transactional(readOnly = true)
    public Optional<Entrenador> encontrarEntrenadorPorId(Long idUsuario){
        return entrenadorRepo.findById(idUsuario);
    }

    @Transactional
    public Entrenador guardarEntrenador(Entrenador entrenador){
        return entrenadorRepo.save(entrenador);
    }

    @Transactional
    public void eliminarEntrenador(Long idUsuario){
        entrenadorRepo.deleteById(idUsuario);
    }
}
