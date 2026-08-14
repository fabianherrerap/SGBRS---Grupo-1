package com.example.demo.entities;

import com.example.demo.id.idLimitacion;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Set;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "limitaciones")
@Entity

public class Limitacion {

    @EmbeddedId
    private idLimitacion id;

    @ManyToOne
    @MapsId("idUsuario")
    @JoinColumn(name = "id_usuario")
    private Usuario usuario;

    @Column(name = "tipo", length = 10)
    private String tipo;

    @Column(name = "descripcion_limitacion", length = 50)
    private String descripcion;

    @Column(name = "severidad_limitacion", length = 15)
    private String severidad;


    @ManyToMany(mappedBy = "lesiones")
    private Set<Deportista> deportistas;


}
