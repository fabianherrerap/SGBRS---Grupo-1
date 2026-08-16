package com.example.demo.services;


import com.example.demo.dto.MetaPersonalDTO;
import com.example.demo.entities.Deportista;
import com.example.demo.entities.MetaPersonal;
import com.example.demo.entities.RegistroCorporal;
import com.example.demo.id.idMetaPersonal;
import com.example.demo.repositories.DeportistaRepository;
import com.example.demo.repositories.MetaPersonalRepository;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
//Indica que la clase es del tipo service que contiene la logica de negocio.
public class MetaPersonalService {

    private final MetaPersonalRepository metaPersonalRepository;

    private final DeportistaRepository deportistaRepository;

    public MetaPersonalService(MetaPersonalRepository metaPersonalRepository, DeportistaRepository deportistaRepository){

        this.metaPersonalRepository = metaPersonalRepository;
        this.deportistaRepository = deportistaRepository;

    }

    // ------------------------METODOS---------------------//

    //Obtener ultima meta de un deportista
    public Optional<MetaPersonal> obtenerUltimaMetaPersonal(Long idDeportista){

        //Retorna ultima meta o retorna tipo vacio.
        return metaPersonalRepository.
                findTopByDeportistaIdUsuarioOrderByIdNroMetaPersonalDesc
                        (idDeportista);

    }

    //Obtiene el ultimo nro de meta para un deportista.
    //Recibe el id del deportista.
    //Entrega el numero que le corresponde a la nueva meta.
    private Integer obtenerSiguienteNroMeta(Long idUsuario){

        //Puede o no puede tener un valor de tipo Meta.
        Optional<MetaPersonal> ultimaMeta =
                obtenerUltimaMetaPersonal(idUsuario);

        //Si el ultimo registro existe.
        if(ultimaMeta.isPresent()){

            return ultimaMeta.get()
                    .getId()
                    .getNroMetaPersonal() + 1;

        }
        else{

            //Retorna 1.
            return 1;

        }

    }

    //Registrar una meta personal.
    //Recibe ID deportista y un DTOMetaPersonal.
    //Busca si el deportista existe.
    //Comprueba datos que ingresan.
    //Genera nuevo numero de meta.
    //Registra en la BD.
    public MetaPersonal registrarMetaPersonal(Long idDeportista, MetaPersonalDTO datos) {

        //Obtiene el deportista por el Id del repositorio.
        //O envia mensaje si no se encuentra en la base de datos.
        Deportista deportista =
                deportistaRepository.findById(idDeportista)
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Deportista no encontrado"
                                )
                        );

        //Verifica datos entrantes.
        if (datos.getPesoIdeal() <= 0) {
            throw new IllegalArgumentException(
                    "El peso debe ser mayor a cero..."
            );
        }
        if (datos.getPorcentajeGrasaObjetivo() <= 0) {
            throw new IllegalArgumentException(
                    "Valor no admisible..."
            );
        }
        if ((datos.getTipoMeta().length()) > 10) {
            throw new IllegalArgumentException(
                    "Excede el limite..."
            );
        }
        if ((datos.getEstadoMeta().length()) > 10) {
            throw new IllegalArgumentException(
                    "Excede el limite..."
            );
        }

        //Crea el nuevo numero de meta.
        Integer nuevoNumero = obtenerSiguienteNroMeta(idDeportista);

        //Crea el nuevo id de MetaPersonal.
        idMetaPersonal id = new idMetaPersonal();
        //Setea los valores del id;
        id.setIdUsuario(idDeportista);
        id.setNroMetaPersonal(nuevoNumero);

        //Crea la nueva MetaPersonal.
        MetaPersonal meta = new MetaPersonal();
        //Setea el deportista y la PK compuesta en el registro.
        meta.setDeportista(deportista);
        meta.setId(id);

        //Setea los valores del registro según DTO.
        meta.setFechaInicio(datos.getFechaInicio());
        meta.setPesoIdeal(datos.getPesoIdeal());
        meta.setPorcentajeGrasaObjetivo(datos.getPorcentajeGrasaObjetivo());
        meta.setTipoMeta(datos.getTipoMeta());
        meta.setEstadoMeta(meta.getEstadoMeta());

        //Indica que la meta se debe almacenar en la base de datos por parte del repository.
        return metaPersonalRepository.save(meta);

    }

}
