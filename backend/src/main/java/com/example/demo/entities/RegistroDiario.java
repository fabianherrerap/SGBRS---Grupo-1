package com.example.demo.entities;

import com.example.demo.id.idRegistroCorporal;
import com.example.demo.id.idRegistroDiario;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "registro_corporal")
@Entity

public class RegistroDiario {

    @EmbeddedId
    private idRegistroDiario id;

    @ManyToOne
    @MapsId("idUsuario")
    @JoinColumn(name = "id_usuario")
    private Usuario usuario;

    @Column(name = "fecha_registro_diario")
    private LocalDate fechaRegistroDiario;

    @Column(name = "entreno_realizado")
    private Boolean entrenamientoRealizado;

    @Column(name = "minuta_cumplida")
    private Boolean minutaCumplida;

    @Column(name = "observacion", length = 50)
    private String observacion;

}
