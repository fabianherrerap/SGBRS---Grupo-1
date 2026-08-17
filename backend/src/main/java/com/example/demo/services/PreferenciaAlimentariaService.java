package com.example.demo.services;



import com.example.demo.dto.PreferenciaAlimentariaDTO;
import com.example.demo.entities.Deportista;
import com.example.demo.entities.PreferenciaAlimentaria;
import com.example.demo.entities.Usuario;
import com.example.demo.id.idPreferenciaAlimentaria;
import com.example.demo.repositories.DeportistaRepository;
import com.example.demo.repositories.PreferenciaAlimentariaRepository;
import com.example.demo.repositories.UsuarioRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
//Indica que la clase es del tipo service que contiene la logica de negocio.
public class PreferenciaAlimentariaService {

    private final PreferenciaAlimentariaRepository preferenciaAlimentariaRepository;

    private final DeportistaRepository deportistaRepository;

    private final UsuarioRepository usuarioRepository;

    public PreferenciaAlimentariaService(
            PreferenciaAlimentariaRepository preferenciaAlimentariaRepository,
            DeportistaRepository deportistaRepository,
            UsuarioRepository usuarioRepository
    ){

        this.preferenciaAlimentariaRepository = preferenciaAlimentariaRepository;
        this.deportistaRepository = deportistaRepository;
        this.usuarioRepository = usuarioRepository;

    }

    // ------------------------METODOS---------------------//

    //Obtener ultima preferencia de un deportista
    public Optional<PreferenciaAlimentaria> obtenerUltimaPreferenciaAlimentaria(Long idDeportista){

        //Retorna ultima meta o retorna tipo vacio.
        return preferenciaAlimentariaRepository.
                findTopByDeportistaIdUsuarioOrderByIdNroPreferenciaDesc
                        (idDeportista);

    }

    //Obtiene el ultimo nro de preferencia para un deportista.
    //Recibe el id del deportista.
    //Entrega el numero que le corresponde a la nueva preferencia.
    private Integer obtenerSiguienteNroPreferencia(Long idUsuario){

        //Puede o no puede tener un valor de tipo Preferencia.
        Optional<PreferenciaAlimentaria> ultimaPreferencia =
                obtenerUltimaPreferenciaAlimentaria(idUsuario);

        //Si el ultimo registro existe.
        if(ultimaPreferencia.isPresent()){

            return ultimaPreferencia.get()
                    .getId()
                    .getNroPreferencia() + 1;

        }
        else{

            //Retorna 1.
            return 1;

        }

    }

    //Registrar una preferencia Alimentaria.
    //Recibe ID deportista y un DTOPreferenciaAlimentaria.
    //Busca si el deportista existe.
    //Comprueba datos que ingresan.
    //Genera nuevo numero de preferencia.
    //Registra en la BD.
    public PreferenciaAlimentaria registrarPreferenciaAlimentaria(String correo, PreferenciaAlimentariaDTO datos) {

        //Busca id usuario(deportista) por el correo del usuario.
        Usuario usuario = usuarioRepository.findByCorreo(correo).orElseThrow(() ->
                new RuntimeException("Usuario no encontrado"));

        //Obtiene el id del usuario = id deportista.
        Long idDeportista = usuario.getIdUsuario();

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
        if (datos.getAlimento().length() > 10) {
            throw new IllegalArgumentException(
                    "Excede caracteres alimento..."
            );
        }
        if (datos.getDescripcion().length() > 50) {
            throw new IllegalArgumentException(
                    "Excede maximo descripcion..."
            );
        }

        //Crea el nuevo numero de preferencia.
        Integer nuevoNumero = obtenerSiguienteNroPreferencia(idDeportista);

        //Crea el nuevo id de PreferenciaAlimentaria.
        idPreferenciaAlimentaria id = new idPreferenciaAlimentaria();
        //Setea los valores del id;
        id.setIdUsuario(idDeportista);
        id.setNroPreferencia(nuevoNumero);

        //Crea la nueva Preferencia.
        PreferenciaAlimentaria preferenciaAlimentaria = new PreferenciaAlimentaria();
        //Setea el deportista y la PK compuesta en el registro.
        preferenciaAlimentaria.setDeportista(deportista);
        preferenciaAlimentaria.setId(id);

        //Setea los valores del registro según DTO.
        preferenciaAlimentaria.setAlimento(datos.getAlimento());
        preferenciaAlimentaria.setDescripcion(datos.getDescripcion());
        preferenciaAlimentaria.setPreferencia(datos.getPreferencia());

        //Indica que la meta se debe almacenar en la base de datos por parte del repository.
        return preferenciaAlimentariaRepository.save(preferenciaAlimentaria);

    }

    //Obtiene todos las preferencias por deportista.
    //Recibe ID deportista.
    public List<PreferenciaAlimentaria> obtenerPreferencias(Long idDeportista){

        return preferenciaAlimentariaRepository.findByDeportistaIdUsuario(idDeportista);

    }


}
