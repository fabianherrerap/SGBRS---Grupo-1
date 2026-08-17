package com.example.demo.services;

import com.example.demo.dto.DeportistaEntrenadorResponseDTO;
import com.example.demo.entities.Deportista;
import com.example.demo.entities.Entrenador;
import com.example.demo.repositories.DeportistaRepository;
import com.example.demo.repositories.EntrenadorRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Comparator;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class EntrenadorService {
    private final EntrenadorRepository entrenadorRepo;
    private final DeportistaRepository deportistaRepository;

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

    /**
     * Asigna el deportista al entrenador que actualmente tiene menos deportistas.
     * Si ya tiene entrenador, no lo reasigna.
     */
    @Transactional
    public DeportistaEntrenadorResponseDTO asignarEntrenadorAutomaticamente(
            Long idDeportista
    ) {
        Deportista deportista = deportistaRepository.findById(idDeportista)
                .orElseThrow(() -> new RuntimeException("Deportista no encontrado"));

        if (deportista.getEntrenador() != null) {
            return convertirDeportista(deportista);
        }

        Entrenador entrenador = entrenadorRepo.findAll()
                .stream()
                .min(Comparator.comparingLong(entrenadorDisponible ->
                        deportistaRepository.countByEntrenador_IdUsuario(
                                entrenadorDisponible.getIdUsuario()
                        )
                ))
                .orElseThrow(() -> new RuntimeException(
                        "No existen entrenadores disponibles"
                ));

        deportista.setEntrenador(entrenador);
        Deportista deportistaGuardado = deportistaRepository.save(deportista);
        return convertirDeportista(deportistaGuardado);
    }

    @Transactional(readOnly = true)
    public List<DeportistaEntrenadorResponseDTO> obtenerDeportistasAsignados(
            Long idEntrenador
    ) {
        entrenadorRepo.findById(idEntrenador)
                .orElseThrow(() -> new RuntimeException("Entrenador no encontrado"));

        return deportistaRepository.findByEntrenador_IdUsuario(idEntrenador)
                .stream()
                .map(this::convertirDeportista)
                .toList();
    }

    private DeportistaEntrenadorResponseDTO convertirDeportista(
            Deportista deportista
    ) {
        DeportistaEntrenadorResponseDTO respuesta =
                new DeportistaEntrenadorResponseDTO();

        respuesta.setIdUsuario(deportista.getIdUsuario());
        respuesta.setNombreUsuario(deportista.getNombreUsuario());
        respuesta.setApellidoUsuario(deportista.getApellidoUsuario());
        respuesta.setEdad(deportista.getEdad());
        respuesta.setSexo(deportista.getSexo());
        respuesta.setAltura(deportista.getAltura());
        respuesta.setPesoKg(deportista.getPesoKg());
        respuesta.setNivelFisico(deportista.getNivelFisico());

        if (deportista.getEntrenador() != null) {
            respuesta.setIdEntrenador(
                    deportista.getEntrenador().getIdUsuario()
            );
        }

        return respuesta;
    }

}

