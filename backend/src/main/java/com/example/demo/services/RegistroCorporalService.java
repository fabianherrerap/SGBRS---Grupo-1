package com.example.demo.services;

import com.example.demo.dto.RegistroCorporalDTO;
import com.example.demo.entities.Deportista;
import com.example.demo.entities.RegistroCorporal;
import com.example.demo.id.idRegistroCorporal;
import com.example.demo.repositories.DeportistaRepository;
import com.example.demo.repositories.RegistroCorporalRepository;
import org.springframework.stereotype.Service;
import java.util.Optional;

@Service
//Indica que la clase contendra la logica de negocio.
public class RegistroCorporalService {

    //Crea como objeto a la interfaz RegistroCorporalRepository.
    private final RegistroCorporalRepository registroCorporalRepository;
    //Crea como objeto la interfaz DeportistaRepository.
    private final DeportistaRepository deportistaRepository;

    //Crea constructor del service con un repositorio como entrada.
    public RegistroCorporalService(RegistroCorporalRepository registroCorporalRepository, DeportistaRepository deportistaRepository) {

        this.registroCorporalRepository = registroCorporalRepository;
        this.deportistaRepository = deportistaRepository;

    }

    // ------------------------METODOS---------------------//

    //Obtener ultimo registro corporal.
        public Optional<RegistroCorporal> obtenerUltimoRegistroCorporal(Long idDeportista){

            //Retorna el ultimo registro o retorna tipo vacio.
            return registroCorporalRepository.
                    findTopByDeportistaIdUsuarioOrderByIdNroRegistroDesc
                            (idDeportista);

        }

    //Obtiene el ultimo nro de registro corporal para un determinado deportista.
    //Recibe el id del deportista.
    //Entrega el numero que le corresponde al nuevo registro.
    private Integer obtenerSiguienteNroRegistro(Long idUsuario) {

        //Puede o no puede tener un valor de tipo Registro.
        //findBy..etc.. Busca el ultimo registro de un determinado deportista.
        Optional<RegistroCorporal> ultimoRegistro =
                obtenerUltimoRegistroCorporal(idUsuario);

        //Si el ultimo registro existe.
        if (ultimoRegistro.isPresent()) {

            //Retorna el ultimo nro de registro + 1.
            return ultimoRegistro.get()
                    .getId()
                    .getNroRegistro() + 1;

        }
        //Si el ultimo registro no existe. Deportista no tiene registros.
        else {

            //Retorna 1.
            return 1;

        }

    }


    //Registrar un Registro corporal.
    //Recibe ID deportista y un DTORegistroCorporal.
    //Busca si el deportista existe.
    //Comprueba datos que ingresan.
    //Genera nuevo nrodeRegistro.
    //Registra en la base de datos.
    public RegistroCorporal registrarRegistroCorporal(Long idDeportista, RegistroCorporalDTO datos) {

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
        if (datos.getPeso() <= 0) {
            throw new IllegalArgumentException(
                    "El peso debe ser mayor a cero..."
            );
        }
        if (datos.getAltura() <= 0) {
            throw new IllegalArgumentException(
                    "La altura debe ser mayor a cero..."
            );
        }

        //Crea el nuevo numero de registro.
        Integer nuevoNumero = obtenerSiguienteNroRegistro(idDeportista);

        //Crea el nuevo id de RegistroCorporal.
        idRegistroCorporal id = new idRegistroCorporal();
        //Setea los valores del id.
        id.setIdUsuario(idDeportista);
        id.setNroRegistro(nuevoNumero);

        //Crea el nuevo RegistroCorporal.
        RegistroCorporal registro = new RegistroCorporal();
        //Setea el deportista y la PK compuesta en el registro.
        registro.setDeportista(deportista);
        registro.setId(id);

        //Setea los valores del registro según el DTO.
        registro.setPeso(datos.getPeso());
        registro.setAltura(datos.getAltura());
        registro.setFechaRegistroCorporal(datos.getFechaRegistroCorporal());
        registro.setCintura(datos.getCintura());
        registro.setMasaMuscular(datos.getMasaMuscular());
        registro.setPorcentajeGrasa(datos.getPorcentajeGrasa());
        registro.setImc((datos.getPeso()) / ((datos.getAltura()) * (datos.getAltura())));

        //Indica al repositorio guardar la nueva tupla en la BD.
        return registroCorporalRepository.save(registro);
    }



}
