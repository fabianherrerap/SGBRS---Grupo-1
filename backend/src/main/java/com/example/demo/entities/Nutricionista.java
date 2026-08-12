package com.example.demo.entities;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.PrimaryKeyJoinColumn;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

@Data
@EqualsAndHashCode(callSuper = true)
@NoArgsConstructor
@AllArgsConstructor
@PrimaryKeyJoinColumn(name = "id_usuario")  // Une la FK de esta tabla con la PK de 'usuarios'
@Table(name = "nutricionistas")
@Entity

public class Nutricionista extends Usuario{
    @Column(name = "numero_usuarios")
    private int numeroUsuarios;
}
