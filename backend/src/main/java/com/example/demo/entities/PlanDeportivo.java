package com.example.demo.entities;
import java.util.Set; // Cambiado de List a Set
import java.util.HashSet;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "PlanDeportivo")
@Entity
public class PlanDeportivo { 
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToMany
    @JoinTable(
        name = "plan_deportista",
        joinColumns = @JoinColumn(name = "plan_id"),
        inverseJoinColumns = @JoinColumn(name = "deportista_id")
    )
    private Set<Deportista> deportistas = new HashSet<>(); 

    @Column(name = "entrenador_id")
    private Long EntrenadorId;

    @Column(name = "estado")
    private String estado;

    //get deportistas
    public Set<Deportista> getDeportistas() {
        return deportistas;
    }

    
}
