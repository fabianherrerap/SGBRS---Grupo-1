package com.example.demo.entities;


import com.example.demo.id.idPreferenciaAlimentaria;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

//Clase de la preferencia alimentaria.
@Data
//Data proporciona getters y setters.
@NoArgsConstructor
@AllArgsConstructor
//Constructores sin argumentos y con los argumentos.
@Table(name = "preferencias_alimentos")
//Crea la tabla en la base de datos, llamada preferencias_alimentos
@Entity
//Establece como entidad en la base de datos.
public class PreferenciaAlimentaria {

    //Indica ID compuesto.
    @EmbeddedId
    private idPreferenciaAlimentaria id;

    //Indica relacion uno es a muchos y relacion FK de id_usuario del deportista con nuestra PK compuesta.
    @ManyToOne
    @MapsId("idUsuario")
    @JoinColumn(name = "id_usuario")
    private Deportista deportista;

    //Columna de preferencia, like, neutral, no like.
    @Column(name = "preferencia", length = 15)
    private String preferencia;

    //Columna de alimento, pollo, arroz, fruta...
    @Column(name = "alimento", length = 10)
    private String alimento;

    //Descripcion detallada.
    @Column(name = "descripcion_preferencia", length = 50)
    private String descripcion;

}
