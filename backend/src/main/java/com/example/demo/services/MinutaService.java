package com.example.demo.services;

import com.example.demo.dto.*;
import com.example.demo.entities.*;
import com.example.demo.repositories.*;
import com.example.demo.dto.MinutaUpdateDTO;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class MinutaService {

    private final MinutaRepository minutaRepository;
    private final NutricionistaRepository nutricionistaRepository;
    private final DeportistaRepository deportistaRepository;

    private final DiaAlimenticioRepository diaAlimenticioRepository;
    private final MinutaDiaRepository minutaDiaRepository;

    private final ComidaRepository comidaRepository;
    private final DiaComidaRepository diaComidaRepository;

    private final AlimentoRepository alimentoRepository;
    private final AlimentoComidaRepository alimentoComidaRepository;

    @Transactional
    public Minuta crearMinuta(MinutaRequestDTO datos) {

        // 1. Buscar al nutricionista.
        Nutricionista nutricionista = nutricionistaRepository
                .findById(datos.getIdNutricionista())
                .orElseThrow(() ->
                        new RuntimeException("Nutricionista no encontrado")
                );

        // 2. Buscar al deportista.
        Deportista deportista = deportistaRepository
                .findById(datos.getIdDeportista())
                .orElseThrow(() ->
                        new RuntimeException("Deportista no encontrado")
                );

        // 3. Crear y guardar la información general de la minuta.
        Minuta minuta = new Minuta();
        minuta.setNutricionista(nutricionista);
        minuta.setDeportista(deportista);
        minuta.setFechaInicio(datos.getFechaInicio());
        minuta.setFechaFin(datos.getFechaFin());
        minuta.setEstado(datos.getEstado());

        minuta = minutaRepository.save(minuta);

        // 4. Crear los días alimenticios de la minuta.
        if (datos.getDias() != null) {

            for (DiaAlimenticioRequestDTO datosDia : datos.getDias()) {

                DiaAlimenticio dia = new DiaAlimenticio();
                dia.setDiaSemana(datosDia.getDiaSemana());
                dia.setCaloriasTotales(datosDia.getCaloriasTotales());

                dia = diaAlimenticioRepository.save(dia);

                // Conectar la minuta con el día alimenticio.
                MinutaDia minutaDia = new MinutaDia();
                minutaDia.setMinuta(minuta);
                minutaDia.setDiaAlimenticio(dia);

                minutaDiaRepository.save(minutaDia);

                // 5. Crear las comidas del día.
                if (datosDia.getComidas() != null) {

                    for (ComidaRequestDTO datosComida : datosDia.getComidas()) {

                        Comida comida = new Comida();
                        comida.setNombre(datosComida.getNombre());
                        comida.setHorario(datosComida.getHorario());

                        comida = comidaRepository.save(comida);

                        // Conectar el día alimenticio con la comida.
                        DiaComida diaComida = new DiaComida();
                        diaComida.setDiaAlimenticio(dia);
                        diaComida.setComida(comida);

                        diaComidaRepository.save(diaComida);

                        // 6. Buscar y conectar los alimentos seleccionados.
                        if (datosComida.getIdsAlimentos() != null) {

                            for (Long idAlimento :
                                    datosComida.getIdsAlimentos()) {

                                Alimento alimento = alimentoRepository
                                        .findById(idAlimento)
                                        .orElseThrow(() ->
                                                new RuntimeException(
                                                        "Alimento no encontrado: "
                                                                + idAlimento
                                                )
                                        );

                                AlimentoComida alimentoComida =
                                        new AlimentoComida();

                                alimentoComida.setComida(comida);
                                alimentoComida.setAlimento(alimento);

                                alimentoComidaRepository.save(alimentoComida);
                            }
                        }
                    }
                }
            }
        }

        return minuta;
    }


    @Transactional(readOnly = true)
    public List<MinutaResponseDTO> obtenerMinutasPorDeportista(
            Long idDeportista
    ) {
        deportistaRepository.findById(idDeportista)
                .orElseThrow(() ->
                        new RuntimeException("Deportista no encontrado")
                );

        return minutaRepository
                .findByDeportista_IdUsuario(idDeportista)
                .stream()
                .map(this::convertirMinuta)
                .toList();
    }

    private MinutaResponseDTO convertirMinuta(Minuta minuta) {

        MinutaResponseDTO respuesta = new MinutaResponseDTO();

        respuesta.setIdMinuta(minuta.getIdMinuta());
        respuesta.setIdNutricionista(
                minuta.getNutricionista().getIdUsuario()
        );
        respuesta.setIdDeportista(
                minuta.getDeportista().getIdUsuario()
        );
        respuesta.setFechaInicio(minuta.getFechaInicio());
        respuesta.setFechaFin(minuta.getFechaFin());
        respuesta.setEstado(minuta.getEstado());

        List<DiaAlimenticioResponseDTO> dias =
                minutaDiaRepository
                        .findByMinuta_IdMinuta(minuta.getIdMinuta())
                        .stream()
                        .map(MinutaDia::getDiaAlimenticio)
                        .map(this::convertirDia)
                        .toList();

        respuesta.setDias(dias);

        return respuesta;
    }

    private DiaAlimenticioResponseDTO convertirDia(
            DiaAlimenticio dia
    ) {
        DiaAlimenticioResponseDTO respuesta =
                new DiaAlimenticioResponseDTO();

        respuesta.setIdDiaAlimenticio(
                dia.getIdDiaAlimenticio()
        );
        respuesta.setDiaSemana(dia.getDiaSemana());
        respuesta.setCaloriasTotales(dia.getCaloriasTotales());

        List<ComidaResponseDTO> comidas =
                diaComidaRepository
                        .findByDiaAlimenticio_IdDiaAlimenticio(
                                dia.getIdDiaAlimenticio()
                        )
                        .stream()
                        .map(DiaComida::getComida)
                        .map(this::convertirComida)
                        .toList();

        respuesta.setComidas(comidas);

        return respuesta;
    }

    private ComidaResponseDTO convertirComida(Comida comida) {

        ComidaResponseDTO respuesta = new ComidaResponseDTO();

        respuesta.setIdComida(comida.getIdComida());
        respuesta.setNombre(comida.getNombre());
        respuesta.setHorario(comida.getHorario());

        List<AlimentoResponseDTO> alimentos =
                alimentoComidaRepository
                        .findByComida_IdComida(comida.getIdComida())
                        .stream()
                        .map(AlimentoComida::getAlimento)
                        .map(this::convertirAlimento)
                        .toList();

        respuesta.setAlimentos(alimentos);

        return respuesta;
    }

    private AlimentoResponseDTO convertirAlimento(
            Alimento alimento
    ) {
        AlimentoResponseDTO respuesta =
                new AlimentoResponseDTO();

        respuesta.setIdAlimento(alimento.getIdAlimento());
        respuesta.setNombre(alimento.getNombreAlimento());
        respuesta.setCalorias(alimento.getCalorias());
        respuesta.setProteinas(alimento.getProteinas());
        respuesta.setCarbohidratos(alimento.getCarbohidratos());
        respuesta.setGrasas(alimento.getGrasas());

        return respuesta;
    }



    @Transactional
    public MinutaResponseDTO actualizarMinuta(
            Long idMinuta,
            MinutaUpdateDTO datos
    ) {
        Minuta minuta = minutaRepository.findById(idMinuta)
                .orElseThrow(() ->
                        new RuntimeException("Minuta no encontrada")
                );

        if (datos.getFechaInicio() != null) {
            minuta.setFechaInicio(datos.getFechaInicio());
        }

        if (datos.getFechaFin() != null) {
            minuta.setFechaFin(datos.getFechaFin());
        }

        if (datos.getEstado() != null) {
            minuta.setEstado(datos.getEstado());
        }

        minuta = minutaRepository.save(minuta);

        return convertirMinuta(minuta);
    }

    @Transactional
    public void eliminarMinuta(Long idMinuta) {

        Minuta minuta = minutaRepository.findById(idMinuta)
                .orElseThrow(() ->
                        new RuntimeException("Minuta no encontrada")
                );

        List<MinutaDia> relacionesDias =
                minutaDiaRepository.findByMinuta_IdMinuta(idMinuta);

        for (MinutaDia relacionDia : relacionesDias) {

            DiaAlimenticio dia =
                    relacionDia.getDiaAlimenticio();

            List<DiaComida> relacionesComidas =
                    diaComidaRepository
                            .findByDiaAlimenticio_IdDiaAlimenticio(
                                    dia.getIdDiaAlimenticio()
                            );

            for (DiaComida relacionComida : relacionesComidas) {

                Comida comida = relacionComida.getComida();

                List<AlimentoComida> relacionesAlimentos =
                        alimentoComidaRepository
                                .findByComida_IdComida(
                                        comida.getIdComida()
                                );

                // Borra las conexiones entre comida y alimentos.
                alimentoComidaRepository
                        .deleteAll(relacionesAlimentos);
                alimentoComidaRepository.flush();

                // Borra la conexión entre el día y la comida.
                diaComidaRepository.delete(relacionComida);
                diaComidaRepository.flush();

                // Borra la comida, pero no los alimentos del catálogo.
                comidaRepository.delete(comida);
                comidaRepository.flush();
            }

            // Borra la conexión entre la minuta y el día.
            minutaDiaRepository.delete(relacionDia);
            minutaDiaRepository.flush();

            // Borra el día alimenticio.
            diaAlimenticioRepository.delete(dia);
            diaAlimenticioRepository.flush();
        }

        minutaRepository.delete(minuta);
    }


    @Transactional(readOnly = true)
    public List<MinutaResponseDTO> obtenerMinutasPorNutricionista(
            Long idNutricionista
    ) {
        nutricionistaRepository.findById(idNutricionista)
                .orElseThrow(() ->
                        new RuntimeException("Nutricionista no encontrado")
                );

        return minutaRepository
                .findByNutricionista_IdUsuario(idNutricionista)
                .stream()
                .map(this::convertirMinuta)
                .toList();
    }


}