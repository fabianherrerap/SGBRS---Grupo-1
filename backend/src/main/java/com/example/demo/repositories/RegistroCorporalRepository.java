package com.example.demo.repositories;

import com.example.demo.entities.RegistroCorporal;
import com.example.demo.id.idRegistroCorporal;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

//Indica que es un repositorio
@Repository

//Declara interfaz que obtendra datos de la BD.
//Al extender jpa <Entidad, tipoDatoPK>
//De este modo se pueden tener los siguientes metodos:
//METODOS:
//save(), findById(), findall(), delete(), deleteById(), existsById(), count().
public interface RegistroCorporalRepository extends JpaRepository<RegistroCorporal, idRegistroCorporal> {

    //Metodo que obtendra el ultimo registro o obtendra vacio.
    Optional<RegistroCorporal>
    findTopByDeportistaIdUsuarioOrderByIdNroRegistroDesc(Long idUsuario);

}
