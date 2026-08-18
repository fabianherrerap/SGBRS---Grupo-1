package com.example.demo.services;

import com.example.demo.dto.DatosDeportistaRequestDTO;
import com.example.demo.dto.DeportistaPerfilResponseDTO;
import com.example.demo.dto.DeportistaPerfilUpdateDTO;
import com.example.demo.dto.LimitacionDTO;
import com.example.demo.dto.LimitacionPreparacionDTO;
import com.example.demo.dto.MetaPersonalDTO;
import com.example.demo.dto.RutinaRecienteDTO;
import com.example.demo.entities.Deportista;
import com.example.demo.entities.Limitacion;
import com.example.demo.entities.MetaPersonal;
import com.example.demo.id.idMetaPersonal;
import com.example.demo.repositories.DeportistaRepository;
import com.example.demo.repositories.LimitacionRepository;
import com.example.demo.repositories.MetaPersonalRepository;
import com.example.demo.repositories.RutinaRepository;
import jakarta.persistence.EntityNotFoundException;
import java.time.LocalDate;
import java.util.HashSet;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class DeportistaService {
    public final DeportistaRepository deportistaRepo;
    private final LimitacionRepository limitacionRepository;
    private final MetaPersonalRepository metaPersonalRepository;
    private final RutinaRepository rutinaRepo;

    @Autowired
    public DeportistaService(
        DeportistaRepository deportistaRepo,
        LimitacionRepository limitacionRepository,
        MetaPersonalRepository metaPersonalRepository,
        RutinaRepository rutinaRepo
    ) {
        this.deportistaRepo = deportistaRepo;
        this.limitacionRepository = limitacionRepository;
        this.metaPersonalRepository = metaPersonalRepository;
        this.rutinaRepo = rutinaRepo;
    }

    // Compatibilidad con las pruebas previas a la incorporación del perfil/meta personal.
    public DeportistaService(
        DeportistaRepository deportistaRepo,
        LimitacionRepository limitacionRepository,
        RutinaRepository rutinaRepo
    ) {
        this(deportistaRepo, limitacionRepository, null, rutinaRepo);
    }

    @Transactional(readOnly = true)
    public List<Deportista> encontrarTodosDeportistas() { return deportistaRepo.findAll(); }

    @Transactional(readOnly = true)
    public Optional<Deportista> encontrarDeportistaPorId(Long idUsuario) {
        return deportistaRepo.findById(idUsuario);
    }

    @Transactional
    public Deportista guardarDeportista(Deportista deportista) { return deportistaRepo.save(deportista); }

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

    public Deportista sobtenerPerfilPorId(Long deportistaId) {
        return deportistaRepo.findById(deportistaId)
            .orElseThrow(() -> new EntityNotFoundException("Deportista no encontrado"));
    }

    @Transactional(readOnly = true)
    public Deportista obtenerPerfilConLimitaciones(Long deportistaId) {
        return deportistaRepo.findByIdConLimitaciones(deportistaId)
            .orElseThrow(() -> new EntityNotFoundException("Deportista no encontrado: " + deportistaId));
    }

    @Transactional(readOnly = true)
    public List<LimitacionPreparacionDTO> obtenerLimitaciones(String correo) {
        Deportista deportista = obtenerDeportistaAutenticado(correo);
        return deportista.getLimitaciones() == null ? List.of() : deportista.getLimitaciones().stream()
            .map(this::convertirLimitacionPreparacion).toList();
    }

    @Transactional
    public void asignarLimitacion(String correo, Long idLimitacion) {
        Deportista deportista = obtenerDeportistaAutenticado(correo);
        Limitacion limitacion = limitacionRepository.findById(idLimitacion)
            .orElseThrow(() -> new EntityNotFoundException("Limitación no encontrada: " + idLimitacion));
        if (deportista.getLimitaciones() == null) deportista.setLimitaciones(new HashSet<>());
        deportista.getLimitaciones().clear();
        deportista.getLimitaciones().add(limitacion);
    }

    @Transactional
    public void quitarLimitacion(String correo, Long idLimitacion) {
        Deportista deportista = obtenerDeportistaAutenticado(correo);
        Limitacion limitacion = limitacionRepository.findById(idLimitacion)
            .orElseThrow(() -> new EntityNotFoundException("Limitación no encontrada: " + idLimitacion));
        if (deportista.getLimitaciones() == null || !deportista.getLimitaciones().remove(limitacion)) {
            throw new EntityNotFoundException("El deportista no tiene asignada la limitación: " + idLimitacion);
        }
    }

    private Deportista obtenerDeportistaAutenticado(String correo) {
        return deportistaRepo.findByCorreo(correo)
            .orElseThrow(() -> new EntityNotFoundException("El usuario autenticado no es un deportista."));
    }

    private LimitacionPreparacionDTO convertirLimitacionPreparacion(Limitacion limitacion) {
        return new LimitacionPreparacionDTO(limitacion.getIdLimitacion(), limitacion.getTipo(),
            limitacion.getDescripcion(), limitacion.getSeveridad());
    }

    @Transactional(readOnly = true)
    public List<RutinaRecienteDTO> obtenerRutinasRecientes(String correo) {
        obtenerDeportistaAutenticado(correo);
        return rutinaRepo.findTop25ByPlanDeportivo_Deportistas_CorreoOrderBySesionIdDesc(correo)
            .stream().map(rutina -> new RutinaRecienteDTO(
                rutina.getSesionId(), rutina.getDia(), rutina.getTipo())).toList();
    }

    @Transactional(readOnly = true)
    public DeportistaPerfilResponseDTO obtenerPerfil(String correo) {
        return convertirPerfil(buscarPorCorreo(correo));
    }

    @Transactional
    public DeportistaPerfilResponseDTO actualizarPerfil(String correo, DeportistaPerfilUpdateDTO datos) {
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
            if (datos.getEdad() < 1 || datos.getEdad() > 120)
                throw new IllegalArgumentException("La edad debe estar entre 1 y 120 años");
            deportista.setEdad(datos.getEdad());
        }
        if (datos.getSexo() != null) {
            validarTexto(datos.getSexo(), "Debe indicar el sexo");
            deportista.setSexo(datos.getSexo().trim());
        }
        if (datos.getAltura() != null) {
            if (datos.getAltura() <= 0) throw new IllegalArgumentException("La altura debe ser mayor que cero");
            deportista.setAltura(datos.getAltura());
        }
        if (datos.getPesoKg() != null) {
            if (datos.getPesoKg() <= 0) throw new IllegalArgumentException("El peso debe ser mayor que cero");
            deportista.setPesoKg(datos.getPesoKg());
        }
        if (datos.getNivelFisico() != null) {
            validarTexto(datos.getNivelFisico(), "Debe indicar el nivel físico");
            deportista.setNivelFisico(datos.getNivelFisico().trim());
        }
        if (datos.getIdsLimitaciones() != null) {
            List<Limitacion> encontradas = limitacionRepository.findAllById(datos.getIdsLimitaciones());
            if (encontradas.size() != datos.getIdsLimitaciones().size())
                throw new IllegalArgumentException("Una o más limitaciones no existen");
            deportista.setLimitaciones(new HashSet<>(encontradas));
        }
        deportistaRepo.save(deportista);
        if (datos.getMetaPersonal() != null) guardarMetaPersonal(deportista, datos.getMetaPersonal());
        return convertirPerfil(deportista);
    }

    private Deportista buscarPorCorreo(String correo) {
        return deportistaRepo.findByCorreo(correo)
            .orElseThrow(() -> new EntityNotFoundException("Deportista no encontrado"));
    }

    private void guardarMetaPersonal(Deportista deportista, MetaPersonalDTO datos) {
        if (datos.getPesoIdeal() == null || datos.getPesoIdeal() <= 0)
            throw new IllegalArgumentException("El peso ideal debe ser mayor que cero");
        if (datos.getPorcentajeGrasaObjetivo() == null || datos.getPorcentajeGrasaObjetivo() < 0
                || datos.getPorcentajeGrasaObjetivo() > 100)
            throw new IllegalArgumentException("El porcentaje de grasa debe estar entre 0 y 100");
        validarLargo(datos.getTipoMeta(), 10, "El tipo de meta");
        validarLargo(datos.getEstadoMeta(), 10, "El estado de la meta");

        MetaPersonal meta = metaPersonalRepository
            .findTopByDeportistaIdUsuarioOrderByIdNroMetaPersonalDesc(deportista.getIdUsuario())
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
        meta.setFechaInicio(datos.getFechaInicio() == null ? LocalDate.now() : datos.getFechaInicio());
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
        Set<Limitacion> seleccionadas = deportista.getLimitaciones() == null ? Set.of() : deportista.getLimitaciones();
        respuesta.setLimitaciones(seleccionadas.stream().map(this::convertirLimitacionPerfil).toList());
        respuesta.setLimitacionesDisponibles(limitacionRepository.findAll().stream()
            .map(this::convertirLimitacionPerfil).toList());
        respuesta.setMetaPersonal(metaPersonalRepository
            .findTopByDeportistaIdUsuarioOrderByIdNroMetaPersonalDesc(deportista.getIdUsuario())
            .map(this::convertirMeta).orElse(null));
        return respuesta;
    }

    private LimitacionDTO convertirLimitacionPerfil(Limitacion limitacion) {
        LimitacionDTO dto = new LimitacionDTO();
        dto.setIdLimitacion(limitacion.getIdLimitacion());
        dto.setTipo(limitacion.getTipo());
        dto.setDescripcion(limitacion.getDescripcion());
        dto.setSeveridad(limitacion.getSeveridad());
        return dto;
    }

    @Transactional(readOnly = true)
    public MetaPersonalDTO obtenerMetaPersonal(Long idDeportista) {
        return metaPersonalRepository
                .findTopByDeportistaIdUsuarioOrderByIdNroMetaPersonalDesc(idDeportista)
                .map(this::convertirMeta)
                .orElse(null);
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
        if (valor.isBlank()) throw new IllegalArgumentException(mensaje);
    }

    private void validarLargo(String valor, int maximo, String nombreCampo) {
        validarTexto(valor, nombreCampo + " no puede estar vacío");
        if (valor.trim().length() > maximo)
            throw new IllegalArgumentException(nombreCampo + " no puede superar " + maximo + " caracteres");
    }
}
