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
    //Recibe correo deportista y un DTOPreferenciaAlimentaria.
    //Busca si el deportista existe.
    //Comprueba datos que ingresan.
    //Genera nuevo numero de preferencia.
    //Registra en la BD.
    public PreferenciaAlimentaria registrarPreferenciaAlimentaria(
            //Datos de entrada, correo del usuario que viene del controller, DTO datos
            String correo,
            PreferenciaAlimentariaDTO datos) {

        //Obtiene el usuario del repositorio desde su correo.
        Usuario usuario = usuarioRepository.findByCorreo(correo)
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));

        //Crea el id del deportista desde la clase deportista.
        Long idDeportista = usuario.getIdUsuario();

        //Busca al deportista en la base de datos.
        Deportista deportista =
                deportistaRepository.findById(idDeportista)
                        .orElseThrow(() ->
                                new RuntimeException("Deportista no encontrado"));

        // Validaciones de datos.
        if (datos == null || datos.getAlimento() == null ||
                datos.getAlimento().isBlank()) {
            throw new IllegalArgumentException("Debe ingresar un alimento.");
        }
        String alimento = datos.getAlimento().trim();
        if (alimento.length() > 50) {
            throw new IllegalArgumentException(
                    "El alimento no puede superar los 50 caracteres."
            );
        }
        if (datos.getPreferencia() == null ||
                !java.util.Set.of("ME_GUSTA", "NEUTRAL", "NO_ME_GUSTA")
                        .contains(datos.getPreferencia())) {
            throw new IllegalArgumentException("Debe seleccionar una preferencia válida.");
        }
        if (datos.getDescripcion() != null &&
                datos.getDescripcion().length() > 50) {

            throw new IllegalArgumentException(
                    "La descripción no puede superar los 50 caracteres."
            );
        }

        //Obtiene el siguiente numero de registro para una preferencia alimentaria asociada a ese deportista.
        Integer nuevoNumero =
                obtenerSiguienteNroPreferencia(idDeportista);

        //Crea el nuevo id de preferencia alimentaria.
        idPreferenciaAlimentaria id =
                new idPreferenciaAlimentaria();

        //Setea los valores para el nuevo id, id del deportista y el nuevo numero de preferencia.
        id.setIdUsuario(idDeportista);
        id.setNroPreferencia(nuevoNumero);

        //Crea la preferencia alimentaria.
        PreferenciaAlimentaria preferenciaAlimentaria =
                new PreferenciaAlimentaria();

        //Setea valores como el deportista asociado y el id compuesto.
        preferenciaAlimentaria.setDeportista(deportista);
        preferenciaAlimentaria.setId(id);

        //Setea los valores recibidos del DTO.
        preferenciaAlimentaria.setAlimento(alimento);
        preferenciaAlimentaria.setDescripcion(datos.getDescripcion());
        preferenciaAlimentaria.setPreferencia(datos.getPreferencia());

        //Almacena en la base de datos la preferencia.
        PreferenciaAlimentaria guardada =
                preferenciaAlimentariaRepository.save(preferenciaAlimentaria);

        return guardada;
    }


}
