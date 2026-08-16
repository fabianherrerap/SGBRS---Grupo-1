package com.example.demo.entities;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import lombok.ToString;
import java.util.Set;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "limitaciones")
@Entity
public class Limitacion {
    /**
     *  Cambio de Enfoque: Catálogo de Limitaciones 
        Las limitaciones son una lista predefinida en el sistema (ej: "Asma", "Hipertensión", "Lesión de Tobillo") que los deportistas simplemente seleccionan:

        Se Elimina la clase idLimitacion y la anotación @EmbeddedId.

        Agrega un ID simple: @Id @GeneratedValue(strategy = GenerationType.IDENTITY) private Long id;

        Elimina por completo la relación @ManyToOne con Usuario (el catálogo no tiene dueño).

        Mantén el @ManyToMany con Deportista.
     */

    @Id 
    @GeneratedValue(strategy = GenerationType.IDENTITY) 
    @Column(name = "id_limitacion")
    private Long idLimitacion; // En Java se usa camelCase (idLimitacion)

    @Column(name = "tipo", length = 10)
    private String tipo;

    @Column(name = "descripcion_limitacion", length = 50)
    private String descripcion;

    @Column(name = "severidad_limitacion", length = 15)
    private String severidad;

    @ManyToMany(mappedBy = "limitaciones") 
    @JsonIgnore
    @EqualsAndHashCode.Exclude
    @ToString.Exclude
    private Set<Deportista> deportistas;
}
