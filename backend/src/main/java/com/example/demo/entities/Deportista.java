package com.example.demo.entities;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.PrimaryKeyJoinColumn;
import jakarta.persistence.Table;

import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import java.util.Set;


@EqualsAndHashCode(callSuper = true)
@NoArgsConstructor
@Entity
@Table(name = "deportistas")
@PrimaryKeyJoinColumn(name = "id_usuario") // se vincula con la columna id_usuario de la tabla padre (Usuario)
public class Deportista extends Usuario {

    //SE ELIMINÓ EL CAMPO "id" PARA EVITAR CONFLICTOS CON LA CLASE PADRE

    @Column(name = "nombre")
    private String nombre;

    @Column(name = "edad")
    private int edad;

    @Column(name = "sexo")
    private String sexo;

    @Column(name = "altura")
    private float altura;

    @Column(name = "peso_kg")
    private float pesoKG;

    @Column(name = "nivel_fisico")
    private String nivelFisico;

    @Column(name = "racha_actual")
    private int rachaActual;

    // un deportista puede tener varios planes deportivos, y un plan puede ser asignado a varios deportistas
    @ManyToMany(mappedBy = "deportistas")
    @JsonIgnoreProperties("deportistas")
    private Set<PlanDeportivo> planes;

    // un deportista puede tener varias limitaciones, y una limitación puede aplicarse a varios deportistas
    @ManyToMany(mappedBy = "deportistas") 
    @JsonIgnoreProperties("deportistas")
    private Set<Limitacion> limitaciones;

    /**
     * Método para obtener las limitaciones del deportista
     * @return Un conjunto de limitaciones
     */
    public Set<Limitacion> getLimitaciones() {
        return limitaciones;
    }
    /** 
     * Método para obtener la lesión del deportista, si existe.
     * @return La limitación de tipo "Lesion" si existe, de lo contrario null.
     */
    public Limitacion getLesion() {
        for (Limitacion limitacion : limitaciones) {
            if ("Lesion".equals(limitacion.getTipo())) {
                return limitacion;
            }
        }
        return null; // Si no tiene lesión, devuelve null
    }
}