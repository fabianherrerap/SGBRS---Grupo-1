package com.example.demo.entities;

import com.example.demo.id.idLimitacion;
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
    @JoinColumn(name = "id_usuario")
    private Usuario usuario;

    @Column(name = "tipo_preferencia", length = 10)
    private String tipo;

    @Column(name = "descripcion_preferencia", length = 50)
    private String descripcion;

}
