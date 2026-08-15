package com.example.demo.dto;

import com.example.demo.entities.PlanDeportivo;
import com.example.demo.entities.Valoracion;
import com.example.demo.entities.Ejercicio;
import com.example.demo.entities.Deportista;
import java.util.List;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class PlanDeportivoPreparacionDTO {

    private Deportista infoDeportista;
    private List<PlanDeportivo> historialPlanes;
    private List<Valoracion> valoracionesRecientes;
    private List<Ejercicio> ejerciciosFiltrados;

    // Constructor vacío obligatorio para que Spring/Jackson procesen el JSON
    public PlanDeportivoPreparacionDTO() {
    }

    // Constructor explícito que elimina el error de "is undefined"
    public PlanDeportivoPreparacionDTO(Deportista infoDeportista, 
                                       List<PlanDeportivo> historialPlanes, 
                                       List<Valoracion> valoracionesRecientes, 
                                       List<Ejercicio> ejerciciosFiltrados) {
        this.infoDeportista = infoDeportista;
        this.historialPlanes = historialPlanes;
        this.valoracionesRecientes = valoracionesRecientes;
        this.ejerciciosFiltrados = ejerciciosFiltrados;
    }
}
