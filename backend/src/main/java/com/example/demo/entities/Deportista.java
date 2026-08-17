package com.example.demo.entities;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;

import lombok.*;

import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.Set;

@Getter
@Setter
@EqualsAndHashCode(callSuper = true)
@NoArgsConstructor
@Entity
@Table(name = "deportistas")
@PrimaryKeyJoinColumn(name = "id_usuario") // PK de Deportista/Usuario
public class Deportista extends Usuario {

    @Column(name = "edad")
    private int edad;

    @Column(name = "sexo")
    private String sexo;

    @Column(name = "altura")
    private float altura;

    // Se renombra a pesoKg y se deja que Spring haga el mapeo automático a "peso_kg"
    private float pesoKg;

    @Column(name = "nivel_fisico")
    private String nivelFisico;

    @Column(name = "racha_actual")
    private int rachaActual;



    // un deportista puede tener varias limitaciones y una limitación puede tener muchos deportistas
    @ManyToMany
    @JoinTable(
        name = "deportista_limitacion",
        joinColumns = @JoinColumn(name = "id_usuario"), // Se conecta con la PK de Deportista/Usuario
        inverseJoinColumns = @JoinColumn(name = "id_limitacion") // Se conecta con la nueva PK simple de Limitacion
    )
    @JsonIgnoreProperties("deportistas")
    private Set<Limitacion> limitaciones;


    @ManyToMany(mappedBy = "deportistas")
    @JsonIgnoreProperties("deportistas")
    private Set<PlanDeportivo> planes;

    /** 
     * Método para obtener la lesión del deportista, si existe.
     * @return La limitación de tipo "Lesion" si existe, de lo contrario null.
     */
    public Limitacion getLesion() {
        if (limitaciones == null) {
            return null;
        }
        for (Limitacion limitacion : limitaciones) {
            if ("Lesion".equals(limitacion.getTipo())) {
                return limitacion;
            }
        }
        return null; // Si no tiene lesión, devuelve null
    }

    @OneToMany(mappedBy = "deportista")
    @JsonIgnoreProperties("deportista") // evita circularidad
    @EqualsAndHashCode.Exclude
    private Set<Valoracion> valoraciones;



    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_nutricionista")
    @ToString.Exclude
    @EqualsAndHashCode.Exclude
    private Nutricionista nutricionista;

    // El entrenador es asignado automáticamente por el sistema.
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_entrenador")
    @ToString.Exclude
    @EqualsAndHashCode.Exclude
    private Entrenador entrenador;
}
