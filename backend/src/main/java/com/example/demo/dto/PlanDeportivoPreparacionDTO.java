package com.example.demo.dto;

import java.util.List;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class PlanDeportivoPreparacionDTO {

    private DeportistaPreparacionDTO infoDeportista;
    private List<PlanDeportivoResumenDTO> historialPlanes;
    private List<ValoracionResumenDTO> valoracionesRecientes;
    private List<EjercicioPreparacionDTO> ejerciciosFiltrados;

    // Constructor vacío obligatorio para que Spring/Jackson procesen el JSON
    public PlanDeportivoPreparacionDTO() {
    }

    // Constructor explícito que elimina el error de "is undefined"
    public PlanDeportivoPreparacionDTO(DeportistaPreparacionDTO infoDeportista,
                                       List<PlanDeportivoResumenDTO> historialPlanes,
                                       List<ValoracionResumenDTO> valoracionesRecientes,
                                       List<EjercicioPreparacionDTO> ejerciciosFiltrados) {
        this.infoDeportista = infoDeportista;
        this.historialPlanes = historialPlanes;
        this.valoracionesRecientes = valoracionesRecientes;
        this.ejerciciosFiltrados = ejerciciosFiltrados;
    }
}
