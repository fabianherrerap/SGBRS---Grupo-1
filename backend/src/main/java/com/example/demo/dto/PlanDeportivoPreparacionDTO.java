package com.example.demo.dto;

import com.example.demo.entities.Ejercicio;
import java.time.LocalDate;
import java.util.List;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class PlanDeportivoPreparacionDTO {

    private DeportistaPreparacionDTO infoDeportista;
    private List<PlanResumenDTO> historialPlanes;
    private List<ValoracionResumenDTO> valoracionesRecientes;
    private List<Ejercicio> ejerciciosFiltrados;

    // Constructor vacío obligatorio para que Spring/Jackson procesen el JSON
    public PlanDeportivoPreparacionDTO() {
    }

    /** Datos planos necesarios para la pantalla, sin relaciones JPA circulares. */
    public record DeportistaPreparacionDTO(
            Long idUsuario,
            String nombreUsuario,
            String apellidoUsuario,
            int edad,
            String sexo,
            float altura,
            float pesoKg,
            String nivelFisico,
            int rachaActual,
            List<LimitacionResumenDTO> limitaciones,
            LimitacionResumenDTO lesion
    ) {}

    public record LimitacionResumenDTO(
            Long idLimitacion,
            String tipo,
            String descripcion,
            String severidad
    ) {}

    public record PlanResumenDTO(Long id, String estado) {}

    public record ValoracionResumenDTO(
            Long idValoracion,
            int puntuacion,
            String comentario,
            LocalDate fecha
    ) {}
}
