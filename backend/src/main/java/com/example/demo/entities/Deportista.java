package com.example.demo.entities;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.OneToMany;
import jakarta.persistence.PrimaryKeyJoinColumn;
import jakarta.persistence.Table;

import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import java.util.Set;


@EqualsAndHashCode(callSuper = true)
@NoArgsConstructor
@Entity
@Table(name = "deportistas")
@PrimaryKeyJoinColumn(name = "id_usuario") // PK de Deportista/Usuario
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

    /*
     Se agregaron estos campos:
        - nombre
        - edad
        - sexo
        - altura
        - pesoKG
        - nivelFisico
        - rachaActual 
        para el envio de informacion al frontend 
    
    */

    public String getNombre() {  
        return nombre;
    }

    public int getEdad() {
        return edad;
    }

    public float getAltura() {
        return altura;
    }

    public float getPesoKG() {
        return pesoKG;
    }

    public String getNivelFisico() {
        return nivelFisico;
    }

    public int getRachaActual() {
        return rachaActual;
    }
    

    // un deportista puede tener varias limitaciones y una limitación puede tener muchos deportistas
    @ManyToMany
    @JoinTable(
        name = "deportista_limitacion",
        joinColumns = @JoinColumn(name = "id_usuario"), // Se conecta con la PK de Deportista/Usuario
        inverseJoinColumns = @JoinColumn(name = "id_limitacion") // Se conecta con la nueva PK simple de Limitacion
    )
    @JsonIgnoreProperties("deportistas")
    @EqualsAndHashCode.Exclude
    private Set<Limitacion> limitaciones;


    @ManyToMany(mappedBy = "deportistas")
    @JsonIgnoreProperties("deportistas")
    @EqualsAndHashCode.Exclude
    private Set<PlanDeportivo> planes;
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

    
}
