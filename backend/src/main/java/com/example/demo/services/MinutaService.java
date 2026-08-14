package com.example.demo.services;

import com.example.demo.dto.ComidaRequestDTO;
import com.example.demo.dto.DiaAlimenticioRequestDTO;
import com.example.demo.dto.MinutaRequestDTO;
import com.example.demo.entities.*;
import com.example.demo.repositories.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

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
}