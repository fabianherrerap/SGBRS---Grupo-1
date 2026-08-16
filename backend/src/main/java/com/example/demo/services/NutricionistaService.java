package com.example.demo.services;

import com.example.demo.dto.DeportistaMonitoreadoResponseDTO;
import com.example.demo.entities.Nutricionista;
import com.example.demo.repositories.DeportistaRepository;
import com.example.demo.repositories.NutricionistaRepository;
import com.example.demo.entities.Deportista;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;
import java.util.Comparator;



@Service
@RequiredArgsConstructor
public class NutricionistaService {
    private final NutricionistaRepository nutricionistaRepository;
    private final DeportistaRepository deportistaRepository;

    private DeportistaMonitoreadoResponseDTO convertirDeportista(
            Deportista deportista
    ) {
        DeportistaMonitoreadoResponseDTO respuesta =
                new DeportistaMonitoreadoResponseDTO();

        respuesta.setIdUsuario(deportista.getIdUsuario());
        respuesta.setNombreUsuario(deportista.getNombreUsuario());
        respuesta.setApellidoUsuario(deportista.getApellidoUsuario());
        respuesta.setEdad(deportista.getEdad());
        respuesta.setSexo(deportista.getSexo());
        respuesta.setAltura(deportista.getAltura());
        respuesta.setPesoKg(deportista.getPesoKG());
        respuesta.setNivelFisico(deportista.getNivelFisico());

        if (deportista.getNutricionista() != null) {
            respuesta.setIdNutricionista(
                    deportista.getNutricionista().getIdUsuario()
            );
        }

        return respuesta;
    }


    @Transactional(readOnly = true)
    public List<DeportistaMonitoreadoResponseDTO>
    obtenerDeportistasMonitoreados(Long idNutricionista) {

        nutricionistaRepository.findById(idNutricionista)
                .orElseThrow(() ->
                        new RuntimeException("Nutricionista no encontrado")
                );

        return deportistaRepository
                .findByNutricionista_IdUsuario(idNutricionista)
                .stream()
                .map(this::convertirDeportista)
                .toList();
    }



    @Transactional
    public DeportistaMonitoreadoResponseDTO
    asignarNutricionistaAutomaticamente(Long idDeportista) {

        Deportista deportista = deportistaRepository
                .findById(idDeportista)
                .orElseThrow(() ->
                        new RuntimeException("Deportista no encontrado")
                );

        // Evita reasignarlo si ya tiene nutricionista.
        if (deportista.getNutricionista() != null) {
            return convertirDeportista(deportista);
        }

        Nutricionista nutricionista = nutricionistaRepository
                .findAll()
                .stream()
                .min(Comparator.comparingLong(
                        n -> deportistaRepository
                                .countByNutricionista_IdUsuario(
                                        n.getIdUsuario()
                                )
                ))
                .orElseThrow(() ->
                        new RuntimeException(
                                "No existen nutricionistas disponibles"
                        )
                );

        deportista.setNutricionista(nutricionista);
        Deportista guardado =
                deportistaRepository.save(deportista);

        return convertirDeportista(guardado);
    }
    public final NutricionistaRepository nutricionistaRepo;

    @Transactional(readOnly = true)
    public List<Nutricionista> encontrarTodosNutricionistas(){
        return nutricionistaRepo.findAll();
    }

    @Transactional(readOnly = true)
    public Optional<Nutricionista> encontrarNutricionistaPorId(Long idUsuario){
        return nutricionistaRepo.findById(idUsuario);
    }

    @Transactional
    public Nutricionista guardarNutricionista(Nutricionista nutricionista){
        return nutricionistaRepo.save(nutricionista);
    }

    @Transactional
    public void eliminarNutricionista(Long idUsuario){
        nutricionistaRepo.deleteById(idUsuario);
    }

}
