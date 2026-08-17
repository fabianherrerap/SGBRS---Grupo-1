package com.example.demo.services;

import com.example.demo.dto.DatosDeportistaRequestDTO;
import com.example.demo.dto.LimitacionPreparacionDTO;
import com.example.demo.dto.RutinaRecienteDTO;
import com.example.demo.entities.Deportista;
import com.example.demo.entities.Limitacion;
import com.example.demo.repositories.DeportistaRepository;
import com.example.demo.repositories.LimitacionRepository;
import com.example.demo.repositories.RutinaRepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;


import java.util.List;
import java.util.Optional;
import java.util.List;
import java.util.HashSet;


@Service
@RequiredArgsConstructor

public class DeportistaService {
    public final DeportistaRepository deportistaRepo;
    private final LimitacionRepository limitacionRepo;
    private final RutinaRepository rutinaRepo;
    

    @Transactional(readOnly = true)
    public List<Deportista> encontrarTodosDeportistas(){
        return deportistaRepo.findAll();
    }

    @Transactional(readOnly = true)
    public Optional<Deportista> encontrarDeportistaPorId(Long idUsuario){
        return deportistaRepo.findById(idUsuario);
    }

    @Transactional
    public Deportista guardarDeportista(Deportista deportista){
        return deportistaRepo.save(deportista);
    }

    @Transactional
    public Deportista actualizarDatosFisicos(String correo, DatosDeportistaRequestDTO request) {
        Deportista deportista = deportistaRepo.findByCorreo(correo)
                .orElseThrow(() -> new RuntimeException("Deportista no encontrado"));

        deportista.setEdad(request.getEdad());
        deportista.setPesoKg(request.getPesoKg());
        deportista.setAltura(request.getAltura());
        deportista.setSexo(request.getSexo());
        deportista.setNivelFisico(request.getNivelFisico());

        return deportistaRepo.save(deportista);
    }

    /**
     * Obtiene el perfil de un deportista por su ID
     * @param deportistaId
     * @return Deportista
     * @throws EntityNotFoundException
     */
    public Deportista sobtenerPerfilPorId(Long deportistaId) {
        Deportista deportista = deportistaRepo.findById(deportistaId).orElse(null);
        if (deportista == null) {
            throw new EntityNotFoundException("Deportista no encontrado");
        }
        return deportista;
    }

    /**
     * Obtiene el perfil de un deportista con sus limitaciones
     * @param deportistaId
     * @return
     */

    @Transactional(readOnly = true)
    public Deportista obtenerPerfilConLimitaciones(Long deportistaId) {
        return deportistaRepo.findByIdConLimitaciones(deportistaId)
            .orElseThrow(() -> new EntityNotFoundException("Deportista no encontrado: " + deportistaId));
    }

    /**
     * Obtiene las limitaciones de un deportista
     * @param correo
     * @return
     */
    @Transactional(readOnly = true)
    public List<LimitacionPreparacionDTO> obtenerLimitaciones(String correo) {
        Deportista deportista = obtenerDeportistaAutenticado(correo);
        return deportista.getLimitaciones() == null ? List.of() : deportista.getLimitaciones().stream()
            .map(this::convertirLimitacion).toList();
    }
    /**
     * Asigna una limitación a un deportista
     * @param correo
     * @param idLimitacion
     */
    @Transactional
    public void asignarLimitacion(String correo, Long idLimitacion) {
        Deportista deportista = obtenerDeportistaAutenticado(correo);
        Limitacion limitacion = limitacionRepo.findById(idLimitacion)
            .orElseThrow(() -> new EntityNotFoundException("Limitación no encontrada: " + idLimitacion));
        if (deportista.getLimitaciones() == null) {
            deportista.setLimitaciones(new HashSet<>());
        }
        deportista.getLimitaciones().clear(); // Esto limpia las limitaciones anteriores para que haya solo una
        deportista.getLimitaciones().add(limitacion);
    }

    /**
     * Quita una limitación de un deportista
     * si el deportista no tiene la limitación, se lanza una excepción
     * @param correo
     * @param idLimitacion
     */
    @Transactional
    public void quitarLimitacion(String correo, Long idLimitacion) {
        Deportista deportista = obtenerDeportistaAutenticado(correo);
        Limitacion limitacion = limitacionRepo.findById(idLimitacion)
            .orElseThrow(() -> new EntityNotFoundException("Limitación no encontrada: " + idLimitacion));
        if (deportista.getLimitaciones() == null || !deportista.getLimitaciones().remove(limitacion)) {
            throw new EntityNotFoundException("El deportista no tiene asignada la limitación: " + idLimitacion);
        }
    }
    /**
     * Obtiene el deportista autenticado
     * si no lo encuentra, lanza una excepción
     * @param correo
     * @return
     */
    private Deportista obtenerDeportistaAutenticado(String correo) {
        return deportistaRepo.findByCorreo(correo)
            .orElseThrow(() -> new EntityNotFoundException("El usuario autenticado no es un deportista."));
    }

    /**
     * Convierte un objeto Limitacion a un objeto LimitacionPreparacionDTO
     * @param limitacion
     * @return DTO (@see LimitacionPreparacionDTO)
     */
    private LimitacionPreparacionDTO convertirLimitacion(Limitacion limitacion) {
        return new LimitacionPreparacionDTO(
            limitacion.getIdLimitacion(), limitacion.getTipo(),
            limitacion.getDescripcion(), limitacion.getSeveridad());
    }
    
    /**
     * Obtiene las rutinas recientes de un deportista
     * @param correo
     * @return DTO (@see RutinaRecienteDTO)
     */
    @Transactional(readOnly = true)
    public List<RutinaRecienteDTO> obtenerRutinasRecientes(String correo) {
        obtenerDeportistaAutenticado(correo);
        return rutinaRepo.findTop25ByPlanDeportivo_Deportistas_CorreoOrderBySesionIdDesc(correo)
            .stream()
            .map(rutina -> new RutinaRecienteDTO(
                rutina.getSesionId(), rutina.getDia(), rutina.getTipo()))
            .toList();
    }

}
