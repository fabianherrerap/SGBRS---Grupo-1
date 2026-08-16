package com.example.demo.entities;

import jakarta.persistence.*;
import lombok.*;

import java.util.ArrayList;
import java.util.List;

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


    @OneToMany(mappedBy = "nutricionista")
    @ToString.Exclude
    @EqualsAndHashCode.Exclude
    private List<Deportista> deportistas = new ArrayList<>();
}
