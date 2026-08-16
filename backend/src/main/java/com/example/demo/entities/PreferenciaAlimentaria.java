package com.example.demo.entities;


import com.example.demo.id.idPreferenciaAlimentaria;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "preferencias_alimentos")
@Entity

public class PreferenciaAlimentaria {

    @EmbeddedId
    private idPreferenciaAlimentaria id;

    @ManyToOne
    @MapsId("idUsuario")
    @JoinColumn(name = "idUsuario")
    private Deportista deportista;

    @Column(name = "preferencia")
    private Boolean preferencia;

    @Column(name = "alimento", length = 10)
    private String alimento;

    @Column(name = "descripcion_preferencia", length = 50)
    private String descripcion;

}
