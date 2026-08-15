package com.example.demo.services;

import com.example.demo.entities.Deportista;
import com.example.demo.repositories.DeportistaRepository;
import jakarta.persistence.EntityNotFoundException;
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
    

    /**
     * Obtiene el perfil de un deportista por su ID
     * @param deportistaId
     * @return Deportista
     * @throws EntityNotFoundException
     */
    public Deportista sobtenerPerfilPorId(Long deportistaId) {
        Deportista deportista = deportistaRepo.findById(deportistaId).orElse(null);
        if (deportista == null) {
            throw new EntityNotFoundException("Deportista no encontrado");
        }
        return deportista;
    }

}
