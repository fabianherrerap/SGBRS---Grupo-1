package com.example.demo.repositories;


import com.example.demo.entities.MetaPersonal;
import com.example.demo.id.idMetaPersonal;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;

//Indica que es un repositorio
@Repository

//Declara la interfaz que obtendra datos de la BD.
//Al extender jpa <Entidad, tipoDatoPK>
//De este modo se pueden tener los siguientes metodos:
//METODOS:
//save(), findById(), findall(), delete(), deleteById(), existsById(), count().
public interface MetaPersonalRepository extends JpaRepository<MetaPersonal, idMetaPersonal> {

    //Metodo que obtendra la ultima meta o vacio.
    Optional<MetaPersonal>
        findTopByDeportistaIdUsuarioOrderByIdNroMetaPersonalDesc
            (Long idUsuario);

}
