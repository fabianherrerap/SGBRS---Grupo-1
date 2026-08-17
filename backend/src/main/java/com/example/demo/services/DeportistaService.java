package com.example.demo.services;

import com.example.demo.dto.DeportistaPerfilResponseDTO;
import com.example.demo.dto.DeportistaPerfilUpdateDTO;
import com.example.demo.dto.DatosDeportistaRequestDTO;
import com.example.demo.dto.LimitacionDTO;
import com.example.demo.dto.MetaPersonalDTO;
import com.example.demo.entities.Deportista;
import com.example.demo.entities.Limitacion;
import com.example.demo.entities.MetaPersonal;
import com.example.demo.id.idMetaPersonal;
import com.example.demo.repositories.DeportistaRepository;
import com.example.demo.repositories.LimitacionRepository;
import com.example.demo.repositories.MetaPersonalRepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;


import java.time.LocalDate;
import java.util.HashSet;
import java.util.List;
import java.util.Optional;
import java.util.Set;


@Service
@RequiredArgsConstructor

public class DeportistaService {
    public final DeportistaRepository deportistaRepo;
    private final LimitacionRepository limitacionRepository;
    private final MetaPersonalRepository metaPersonalRepository;
    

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

    @Transactional(readOnly = true)
    public DeportistaPerfilResponseDTO obtenerPerfil(String correo) {
        Deportista deportista = buscarPorCorreo(correo);
        return convertirPerfil(deportista);
    }

    @Transactional
    public DeportistaPerfilResponseDTO actualizarPerfil(
            String correo,
            DeportistaPerfilUpdateDTO datos
    ) {
        Deportista deportista = buscarPorCorreo(correo);

        if (datos.getNombreUsuario() != null) {
            validarTexto(datos.getNombreUsuario(), "El nombre no puede estar vacío");
            deportista.setNombreUsuario(datos.getNombreUsuario().trim());
        }
        if (datos.getApellidoUsuario() != null) {
            validarTexto(datos.getApellidoUsuario(), "El apellido no puede estar vacío");
            deportista.setApellidoUsuario(datos.getApellidoUsuario().trim());
        }
        if (datos.getEdad() != null) {
            if (datos.getEdad() < 1 || datos.getEdad() > 120) {
                throw new IllegalArgumentException("La edad debe estar entre 1 y 120 años");
            }
            deportista.setEdad(datos.getEdad());
        }
        if (datos.getSexo() != null) {
            validarTexto(datos.getSexo(), "Debe indicar el sexo");
            deportista.setSexo(datos.getSexo().trim());
        }
        if (datos.getAltura() != null) {
            if (datos.getAltura() <= 0) {
                throw new IllegalArgumentException("La altura debe ser mayor que cero");
            }
            deportista.setAltura(datos.getAltura());
        }
        if (datos.getPesoKg() != null) {
            if (datos.getPesoKg() <= 0) {
                throw new IllegalArgumentException("El peso debe ser mayor que cero");
            }
            deportista.setPesoKg(datos.getPesoKg());
        }
        if (datos.getNivelFisico() != null) {
            validarTexto(datos.getNivelFisico(), "Debe indicar el nivel físico");
            deportista.setNivelFisico(datos.getNivelFisico().trim());
        }

        if (datos.getIdsLimitaciones() != null) {
            List<Limitacion> encontradas = limitacionRepository.findAllById(
                    datos.getIdsLimitaciones()
            );
            if (encontradas.size() != datos.getIdsLimitaciones().size()) {
                throw new IllegalArgumentException("Una o más limitaciones no existen");
            }
            deportista.setLimitaciones(new HashSet<>(encontradas));
        }

        deportistaRepo.save(deportista);

        if (datos.getMetaPersonal() != null) {
            guardarMetaPersonal(deportista, datos.getMetaPersonal());
        }

        return convertirPerfil(deportista);
    }

    private Deportista buscarPorCorreo(String correo) {
        return deportistaRepo.findByCorreo(correo)
                .orElseThrow(() -> new EntityNotFoundException("Deportista no encontrado"));
    }

    private void guardarMetaPersonal(Deportista deportista, MetaPersonalDTO datos) {
        if (datos.getPesoIdeal() == null || datos.getPesoIdeal() <= 0) {
            throw new IllegalArgumentException("El peso ideal debe ser mayor que cero");
        }
        if (datos.getPorcentajeGrasaObjetivo() == null
                || datos.getPorcentajeGrasaObjetivo() < 0
                || datos.getPorcentajeGrasaObjetivo() > 100) {
            throw new IllegalArgumentException("El porcentaje de grasa debe estar entre 0 y 100");
        }
        validarLargo(datos.getTipoMeta(), 10, "El tipo de meta");
        validarLargo(datos.getEstadoMeta(), 10, "El estado de la meta");

        MetaPersonal meta = metaPersonalRepository
                .findTopByDeportistaIdUsuarioOrderByIdNroMetaPersonalDesc(
                        deportista.getIdUsuario()
                )
                .orElseGet(() -> {
                    MetaPersonal nueva = new MetaPersonal();
                    idMetaPersonal id = new idMetaPersonal();
                    id.setNroMetaPersonal(1);
                    id.setIdUsuario(deportista.getIdUsuario());
                    nueva.setId(id);
                    nueva.setDeportista(deportista);
                    return nueva;
                });

        meta.setTipoMeta(datos.getTipoMeta().trim());
        meta.setPesoIdeal(datos.getPesoIdeal());
        meta.setPorcentajeGrasaObjetivo(datos.getPorcentajeGrasaObjetivo());
        meta.setFechaInicio(
                datos.getFechaInicio() == null ? LocalDate.now() : datos.getFechaInicio()
        );
        meta.setFechaFin(datos.getFechaFin());
        meta.setEstadoMeta(datos.getEstadoMeta().trim());
        metaPersonalRepository.save(meta);
    }

    private DeportistaPerfilResponseDTO convertirPerfil(Deportista deportista) {
        DeportistaPerfilResponseDTO respuesta = new DeportistaPerfilResponseDTO();
        respuesta.setIdUsuario(deportista.getIdUsuario());
        respuesta.setNombreUsuario(deportista.getNombreUsuario());
        respuesta.setApellidoUsuario(deportista.getApellidoUsuario());
        respuesta.setCorreo(deportista.getCorreo());
        respuesta.setEdad(deportista.getEdad());
        respuesta.setSexo(deportista.getSexo());
        respuesta.setAltura(deportista.getAltura());
        respuesta.setPesoKg(deportista.getPesoKg());
        respuesta.setNivelFisico(deportista.getNivelFisico());
        respuesta.setRachaActual(deportista.getRachaActual());

        Set<Limitacion> seleccionadas = deportista.getLimitaciones() == null
                ? Set.of()
                : deportista.getLimitaciones();
        respuesta.setLimitaciones(
                seleccionadas.stream().map(this::convertirLimitacion).toList()
        );
        respuesta.setLimitacionesDisponibles(
                limitacionRepository.findAll().stream()
                        .map(this::convertirLimitacion)
                        .toList()
        );
        respuesta.setMetaPersonal(
                metaPersonalRepository
                        .findTopByDeportistaIdUsuarioOrderByIdNroMetaPersonalDesc(
                                deportista.getIdUsuario()
                        )
                        .map(this::convertirMeta)
                        .orElse(null)
        );
        return respuesta;
    }

    private LimitacionDTO convertirLimitacion(Limitacion limitacion) {
        LimitacionDTO dto = new LimitacionDTO();
        dto.setIdLimitacion(limitacion.getIdLimitacion());
        dto.setTipo(limitacion.getTipo());
        dto.setDescripcion(limitacion.getDescripcion());
        dto.setSeveridad(limitacion.getSeveridad());
        return dto;
    }

    private MetaPersonalDTO convertirMeta(MetaPersonal meta) {
        MetaPersonalDTO dto = new MetaPersonalDTO();
        dto.setTipoMeta(meta.getTipoMeta());
        dto.setPesoIdeal(meta.getPesoIdeal());
        dto.setPorcentajeGrasaObjetivo(meta.getPorcentajeGrasaObjetivo());
        dto.setFechaInicio(meta.getFechaInicio());
        dto.setFechaFin(meta.getFechaFin());
        dto.setEstadoMeta(meta.getEstadoMeta());
        return dto;
    }

    private void validarTexto(String valor, String mensaje) {
        if (valor.isBlank()) {
            throw new IllegalArgumentException(mensaje);
        }
    }

    private void validarLargo(String valor, int maximo, String nombreCampo) {
        validarTexto(valor, nombreCampo + " no puede estar vacío");
        if (valor.trim().length() > maximo) {
            throw new IllegalArgumentException(
                    nombreCampo + " no puede superar " + maximo + " caracteres"
            );
        }
    }

}
