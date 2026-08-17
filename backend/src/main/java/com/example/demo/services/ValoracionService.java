package com.example.demo.services;

import com.example.demo.dto.ValoracionRequestDTO;
import com.example.demo.dto.ValoracionResumenDTO;
import com.example.demo.entities.Deportista;
import com.example.demo.entities.Rutina;
import com.example.demo.repositories.DeportistaRepository;
import com.example.demo.repositories.RutinaRepository;
import jakarta.persistence.EntityNotFoundException;
import java.time.LocalDate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.example.demo.repositories.ValoracionRepository;
import com.example.demo.entities.Valoracion;

import java.util.List;

@Service
public class ValoracionService {
    /* inyectar repository */
    private final ValoracionRepository valoracionRepo;
    private final DeportistaRepository deportistaRepo;
    private final RutinaRepository rutinaRepo;

    public ValoracionService(ValoracionRepository valoracionRepo,
                             DeportistaRepository deportistaRepo,
                             RutinaRepository rutinaRepo) {
        this.valoracionRepo = valoracionRepo;
        this.deportistaRepo = deportistaRepo;
        this.rutinaRepo = rutinaRepo;
    }

    /**
     * Crea una nueva valoración asociada a un deportista y una rutina.
     * @param correo
     * @param request
     * @return DTO (@see ValoracionResumenDTO)
     * @exception IllegalArgumentException si los datos recibidos son inválidos
     */
    @Transactional
    public ValoracionResumenDTO crearValoracion(String correo, ValoracionRequestDTO request) {
        if (request == null || request.getRutinaId() == null) {
            throw new IllegalArgumentException("La rutina es obligatoria.");
        }
        if (request.getPuntuacion() < 1 || request.getPuntuacion() > 5) {
            throw new IllegalArgumentException("La puntuación debe estar entre 1 y 5.");
        }
        if (request.getComentario() == null || request.getComentario().isBlank()) {
            throw new IllegalArgumentException("El comentario es obligatorio.");
        }
        Deportista deportista = deportistaRepo.findByCorreo(correo)
            .orElseThrow(() -> new EntityNotFoundException("El usuario autenticado no es un deportista."));
        Rutina rutina = rutinaRepo.findById(request.getRutinaId())
            .orElseThrow(() -> new EntityNotFoundException("Rutina no encontrada: " + request.getRutinaId()));

        Valoracion valoracion = new Valoracion();
        valoracion.setDeportista(deportista);
        valoracion.setRutina(rutina);
        valoracion.setPuntuacion(request.getPuntuacion());
        valoracion.setComentario(request.getComentario().trim());
        valoracion.setFecha(LocalDate.now());
        Valoracion guardada = valoracionRepo.save(valoracion);
        return new ValoracionResumenDTO(
            guardada.getIdValoracion(), guardada.getPuntuacion(), guardada.getComentario(),
            guardada.getFecha().toString(), rutina.getSesionId());
    }

    public List<Valoracion> obtenerUltimasValoraciones(Long UsuarioId){


        // Utilizamos el método del repositorio para obtener las últimas valoraciones
        
        return valoracionRepo.findTop7ByDeportista_IdUsuarioOrderByFechaDesc(UsuarioId);
    }

}
