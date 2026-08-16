package com.example.demo.repositories;


import com.example.demo.entities.MetaPersonal;
import com.example.demo.entities.PreferenciaAlimentaria;
import com.example.demo.id.idPreferenciaAlimentaria;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

//Indica que es un repositorio
@Repository
//Declara la interfaz que obtendra datos de la BD.
//Al extender jpa <Entidad, tipoDatoPK>
//De este modo se pueden tener los siguientes metodos:
//METODOS:
//save(), findById(), findall(), delete(), deleteById(), existsById(), count().
public interface PreferenciaAlimentariaRepository extends JpaRepository<PreferenciaAlimentaria, idPreferenciaAlimentaria> {

    //Metodo que obtendra la ultima preferencia o vacio.
    Optional<PreferenciaAlimentaria>
        findTopByDeportistaIdUsuarioOrderByIdNroPreferenciaDesc
            (Long idUsuario);

    //Metodo que retorna una lista con todas las preferencias de un deportista.
    List<PreferenciaAlimentaria>
        findByDeportistaIdUsuario
            (Long idDeportista);
}
