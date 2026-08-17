package com.example.demo.services;

import com.example.demo.dto.DeportistaMonitoreadoResponseDTO;
import com.example.demo.entities.Nutricionista;
import com.example.demo.repositories.DeportistaRepository;
import com.example.demo.repositories.NutricionistaRepository;
import com.example.demo.entities.Deportista;
import com.example.demo.dto.FichaNutricionalResponseDTO;
import com.example.demo.dto.LimitacionDTO;
import com.example.demo.dto.MetaPersonalDTO;
import com.example.demo.dto.PreferenciaAlimentariaDTO;
import com.example.demo.dto.RegistroCorporalDTO;

import com.example.demo.repositories.MetaPersonalRepository;
import com.example.demo.repositories.PreferenciaAlimentariaRepository;
import com.example.demo.repositories.RegistroCorporalRepository;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.Optional;
import java.util.Comparator;
import java.util.Collections;


@Service
@RequiredArgsConstructor
public class NutricionistaService {

    private final NutricionistaRepository nutricionistaRepository;
    private final DeportistaRepository deportistaRepository;
    private final PreferenciaAlimentariaRepository preferenciaAlimentariaRepository;
    private final MetaPersonalRepository metaPersonalRepository;
    private final RegistroCorporalRepository registroCorporalRepository;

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
        respuesta.setPesoKg(deportista.getPesoKg());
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


    @Transactional(readOnly = true)
    public FichaNutricionalResponseDTO obtenerFichaNutricional(
            Long idNutricionista,
            Long idDeportista
    ) {
        Deportista deportista = deportistaRepository
                .findById(idDeportista)
                .orElseThrow(() ->
                        new ResponseStatusException(
                                HttpStatus.NOT_FOUND,
                                "Deportista no encontrado"
                        )
                );

        if (
                deportista.getNutricionista() == null ||
                        !deportista.getNutricionista()
                                .getIdUsuario()
                                .equals(idNutricionista)
        ) {
            throw new ResponseStatusException(
                    HttpStatus.FORBIDDEN,
                    "El deportista no está asignado a este nutricionista"
            );
        }

        FichaNutricionalResponseDTO respuesta =
                new FichaNutricionalResponseDTO();

        respuesta.setIdDeportista(deportista.getIdUsuario());
        respuesta.setNombreUsuario(deportista.getNombreUsuario());
        respuesta.setApellidoUsuario(deportista.getApellidoUsuario());

        respuesta.setPreferencias(
                preferenciaAlimentariaRepository
                        .findByDeportistaIdUsuario(idDeportista)
                        .stream()
                        .map(preferencia -> {
                            PreferenciaAlimentariaDTO dto =
                                    new PreferenciaAlimentariaDTO();

                            dto.setPreferencia(
                                    preferencia.getPreferencia()
                            );
                            dto.setAlimento(
                                    preferencia.getAlimento()
                            );
                            dto.setDescripcion(
                                    preferencia.getDescripcion()
                            );

                            return dto;
                        })
                        .toList()
        );

        respuesta.setLimitaciones(
                (deportista.getLimitaciones() == null
                        ? Collections
                        .<com.example.demo.entities.Limitacion>emptySet()
                        : deportista.getLimitaciones())
                        .stream()
                        .map(limitacion -> {
                            LimitacionDTO dto = new LimitacionDTO();

                            dto.setIdLimitacion(
                                    limitacion.getIdLimitacion()
                            );
                            dto.setTipo(limitacion.getTipo());
                            dto.setDescripcion(
                                    limitacion.getDescripcion()
                            );
                            dto.setSeveridad(
                                    limitacion.getSeveridad()
                            );

                            return dto;
                        })
                        .toList()
        );

        respuesta.setMetaPersonal(
                metaPersonalRepository
                        .findTopByDeportistaIdUsuarioOrderByIdNroMetaPersonalDesc(
                                idDeportista
                        )
                        .map(meta -> {
                            MetaPersonalDTO dto = new MetaPersonalDTO();

                            dto.setTipoMeta(meta.getTipoMeta());
                            dto.setPesoIdeal(meta.getPesoIdeal());
                            dto.setPorcentajeGrasaObjetivo(
                                    meta.getPorcentajeGrasaObjetivo()
                            );
                            dto.setFechaInicio(meta.getFechaInicio());
                            dto.setFechaFin(meta.getFechaFin());
                            dto.setEstadoMeta(meta.getEstadoMeta());

                            return dto;
                        })
                        .orElse(null)
        );

        respuesta.setUltimoRegistroCorporal(
                registroCorporalRepository
                        .findTopByDeportistaIdUsuarioOrderByIdNroRegistroDesc(
                                idDeportista
                        )
                        .map(registro -> {
                            RegistroCorporalDTO dto =
                                    new RegistroCorporalDTO();

                            dto.setFechaRegistroCorporal(
                                    registro.getFechaRegistroCorporal()
                            );
                            dto.setPeso(registro.getPeso());
                            dto.setAltura(registro.getAltura());
                            dto.setImc(registro.getImc());
                            dto.setPorcentajeGrasa(
                                    registro.getPorcentajeGrasa()
                            );
                            dto.setMasaMuscular(
                                    registro.getMasaMuscular()
                            );
                            dto.setCintura(registro.getCintura());

                            return dto;
                        })
                        .orElse(null)
        );

        return respuesta;
    }
}
