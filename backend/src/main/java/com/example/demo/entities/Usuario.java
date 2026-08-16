package com.example.demo.entities;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.*;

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

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "usuarios")
@Inheritance(strategy = InheritanceType.JOINED)
@Entity

public class Usuario {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_usuario")
    private Long idUsuario;

    @Column(name = "nombre_usuario", length = 50)
    private String nombreUsuario;

    @Column(name = "apellido_usuario", length = 50)
    private String apellidoUsuario;

    @Column(name = "correo_usuario", length = 50, unique = true, nullable = false)
    private String correo;

    @Column(name = "contrasena", length = 255, nullable = false)
    private String contrasena;

    @Column(name = "estado", nullable = false)
    private boolean estado;


    @Column(name = "contrasena", length = 50, nullable = false)
    @JsonIgnore // no se envia la contraseña al frontend para que el entrenador no pueda verla
    private String contrasena;


}
