package com.example.demo.services;

import com.example.demo.dto.DatosDeportistaRequestDTO;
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
    public Deportista actualizarDatosFisicos(String correo, DatosDeportistaRequestDTO request) {
        Deportista deportista = deportistaRepo.findByCorreo(correo)
                .orElseThrow(() -> new RuntimeException("Deportista no encontrado"));

        deportista.setEdad(request.getEdad());
        deportista.setPesoKg(request.getPesoKg());
        deportista.setAltura(request.getAltura());
        deportista.setSexo(request.getSexo());
        deportista.setNivelFisico(request.getNivelFisico());

        return deportistaRepo.save(deportista);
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
