package com.example.demo.services;

import com.example.demo.entities.Deportista;
import com.example.demo.repositories.DeportistaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class DeportistaService {
    public final DeportistaRepository deportistaRepo;

    @Transactional(readOnly = true)
    public List<Deportista> encontrarTodosDeportistas(){
        return deportistaRepo.findAll();
    }

    @Transactional(readOnly = true)
    public Optional<Deportista> encontrarDeportistaPorId(Long idUsuario){
        return deportistaRepo.findById(idUsuario);
    }

    @Transactional
    public Deportista guardarDeportista(Deportista deportista){
        return deportistaRepo.save(deportista);
    }

    @Transactional
    public void eliminarDeportista(Long idUsuario){
        deportistaRepo.deleteById(idUsuario);
    }
}
