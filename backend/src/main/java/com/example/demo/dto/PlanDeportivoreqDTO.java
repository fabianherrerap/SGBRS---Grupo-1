package com.example.demo.dto;
import java.util.List; 
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;



@Data
@NoArgsConstructor
@AllArgsConstructor

public class PlanDeportivoreqDTO {
    private Long deportistaId;
    private Long entrenadorId;
    private String estado;
    private List<String> diasDescanso; // Atributo para almacenar los dias de descanso (no necesario en la base de datos)
    private RutinaDTO rutinas;


    public Long getDeportistaId() {
        return deportistaId;
    }

    public void setDeportistaId(Long deportistaId) {
        this.deportistaId = deportistaId;
    }

    public Long getEntrenadorId() {
        return entrenadorId;
    }

    public void setEntrenadorId(Long entrenadorId) {
        this.entrenadorId = entrenadorId;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public RutinaDTO getRutinas() {
        return rutinas;
    }
}
