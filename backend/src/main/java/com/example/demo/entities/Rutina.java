package com.example.demo.entities;

import jakarta.persistence.*;

import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import lombok.ToString;

import java.util.Set;



import java.util.HashSet;


// Los @ son anotaciones, le dicen a spring como debe comportarse una clase, atributo o metodo.
// @Data: Herramienta de Lombok (librería). Genera getters, setters, constructor, etc.
// @NoArgsConstructor: Genera automáticamente un constructor vacío (sin parámetros).
// @AllArgsConstructor: Genera automáticamente un constructor con todos los parámetros de la clase.
// @Table: Define el nombre de la tabla en la base de datos
// @Inheritance(strategy = InheritanceType.JOINED):Indica que cada clase de la jerarquía (padre e hijas) tendrá su propia
//                                                 tabla independiente en la base de datos, conectadas entre sí mediante llaves foráneas.
//                                                 Inheritance le dice a Hibernate como mapear una herencia en java.
// @Entity: Le dice a spring y a Hibernate (framework que funciona como puente entre la BD y el backend) que la clase
//          es una entidad en la base de datos
// @Id: Marca un atributo como la PK de la tabla
// @GeneratedValue: Indica que la base de datos debe generar el valor de @Id de forma automatica.
// @Column: Crea una columna en la tabla de la base de datos.

// Cambiar @Data por @getter y @setter para evitar complicaciones.

@Data
@NoArgsConstructor
@Table(name = "rutina")
@Inheritance(strategy = InheritanceType.JOINED)
@Entity
public class Rutina {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "sesion_id") 
    private Long sesionId;    


    @Column(name = "tipo")
    private String tipo;
    

    // n:n entre Rutina y Ejercicio
    @ManyToMany
    @JoinTable(
        name = "detalles_sesion",
        joinColumns = @JoinColumn(name = "sesion_id"),
        inverseJoinColumns = @JoinColumn(name = "ejercicio_id")
    )
    @ToString.Exclude // SOLUCIÓN: Evita bucles de texto con Ejercicio
    @EqualsAndHashCode.Exclude
    private Set<Ejercicio> ejercicios = new HashSet<>();    

    // n:n entre Rutina y Valoracion
    @ManyToMany
    @JoinTable(
        name = "valoracion_rutina",
        joinColumns = @JoinColumn(name = "rutina_id"),
        inverseJoinColumns = @JoinColumn(name = "valoracion_id")
    )

    private Set<Valoracion> valoraciones = new HashSet<>();

    //get valoraciones
    public Set<Valoracion> getValoraciones() {
        return valoraciones;
    }

    //get ejercicios
    public Set<Ejercicio> getEjercicios() {
        return ejercicios;
    }


    // Muchas rutinas pertenecen a un solo plan deportivo
    @ManyToOne
    @JoinColumn(name = "id_plan_deportivo") 
    private PlanDeportivo planDeportivo;

    

}