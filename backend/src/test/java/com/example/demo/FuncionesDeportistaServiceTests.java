package com.example.demo;

import com.example.demo.dto.ValoracionRequestDTO;
import com.example.demo.dto.ValoracionResumenDTO;
import com.example.demo.entities.Deportista;
import com.example.demo.entities.Limitacion;
import com.example.demo.entities.Rutina;
import com.example.demo.entities.Valoracion;
import com.example.demo.repositories.DeportistaRepository;
import com.example.demo.repositories.LimitacionRepository;
import com.example.demo.repositories.RutinaRepository;
import com.example.demo.repositories.ValoracionRepository;
import com.example.demo.services.DeportistaService;
import com.example.demo.services.ValoracionService;
import java.time.LocalDate;
import java.util.HashSet;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

class FuncionesDeportistaServiceTests {
    // Este test para verificar que la primera limitación asignada se conserva
    @Test
    void asignaPrimeraLimitacionYCambiaAOtraSinConservarLaAnterior() {
        DeportistaRepository deportistaRepo = mock(DeportistaRepository.class);
        LimitacionRepository limitacionRepo = mock(LimitacionRepository.class);
        DeportistaService service = new DeportistaService(deportistaRepo, limitacionRepo, mock(RutinaRepository.class));
        Deportista deportista = new Deportista();
        deportista.setLimitaciones(new HashSet<>());
        Limitacion rodilla = limitacion(5L, "Rodilla");
        Limitacion lumbar = limitacion(6L, "Lumbar");
        when(deportistaRepo.findByCorreo("deportista@test.cl")).thenReturn(Optional.of(deportista));
        when(limitacionRepo.findById(5L)).thenReturn(Optional.of(rodilla));
        when(limitacionRepo.findById(6L)).thenReturn(Optional.of(lumbar));

        service.asignarLimitacion("deportista@test.cl", 5L);
        assertEquals(1, deportista.getLimitaciones().size());
        assertTrue(deportista.getLimitaciones().contains(rodilla));

        service.asignarLimitacion("deportista@test.cl", 6L);

        assertEquals(1, deportista.getLimitaciones().size());
        assertFalse(deportista.getLimitaciones().contains(rodilla));
        assertTrue(deportista.getLimitaciones().contains(lumbar));
        assertEquals("Lumbar", deportista.getLesion().getDescripcion());
    }

    @Test
    void reemplazaTodasLasAsociacionesAntiguasPorLaElegida() {
        DeportistaRepository deportistaRepo = mock(DeportistaRepository.class);
        LimitacionRepository limitacionRepo = mock(LimitacionRepository.class);
        DeportistaService service = new DeportistaService(
            deportistaRepo, limitacionRepo, mock(RutinaRepository.class));
        Deportista deportista = new Deportista();
        deportista.setLimitaciones(new HashSet<>(List.of(
            limitacion(1L, "Rodilla"), limitacion(2L, "Lumbar"), limitacion(3L, "Tobillo"))));
        Limitacion hombro = limitacion(4L, "Hombro");
        when(deportistaRepo.findByCorreo("deportista@test.cl")).thenReturn(Optional.of(deportista));
        when(limitacionRepo.findById(4L)).thenReturn(Optional.of(hombro));

        service.asignarLimitacion("deportista@test.cl", 4L);

        assertEquals(Set.of(hombro), deportista.getLimitaciones());
    }

    @Test
    void rechazaUsuarioQueNoEsDeportistaYLimitacionInexistente() {
        DeportistaRepository deportistaRepo = mock(DeportistaRepository.class);
        LimitacionRepository limitacionRepo = mock(LimitacionRepository.class);
        DeportistaService service = new DeportistaService(deportistaRepo, limitacionRepo, mock(RutinaRepository.class));

        assertThrows(RuntimeException.class, () -> service.asignarLimitacion("otro@test.cl", 5L));

        Deportista deportista = new Deportista();
        when(deportistaRepo.findByCorreo("deportista@test.cl")).thenReturn(Optional.of(deportista));
        assertThrows(RuntimeException.class, () -> service.asignarLimitacion("deportista@test.cl", 99L));
    }

    @Test
    void creaValoracionConDeportistaAutenticadoRutinaYFechaActual() {
        ValoracionRepository valoracionRepo = mock(ValoracionRepository.class);
        DeportistaRepository deportistaRepo = mock(DeportistaRepository.class);
        RutinaRepository rutinaRepo = mock(RutinaRepository.class);
        ValoracionService service = new ValoracionService(valoracionRepo, deportistaRepo, rutinaRepo);
        Deportista deportista = new Deportista();
        Rutina rutina = new Rutina();
        rutina.setSesionId(25L);
        when(deportistaRepo.findByCorreo("deportista@test.cl")).thenReturn(Optional.of(deportista));
        when(rutinaRepo.findById(25L)).thenReturn(Optional.of(rutina));
        when(valoracionRepo.save(any(Valoracion.class))).thenAnswer(invocacion -> {
            Valoracion guardada = invocacion.getArgument(0);
            guardada.setIdValoracion(8L);
            return guardada;
        });
        ValoracionRequestDTO request = new ValoracionRequestDTO();
        request.setRutinaId(25L);
        request.setPuntuacion(4);
        request.setComentario("Buena rutina");

        ValoracionResumenDTO resultado = service.crearValoracion("deportista@test.cl", request);

        assertEquals(8L, resultado.getIdValoracion());
        assertEquals(25L, resultado.getRutinaId());
        assertEquals(LocalDate.now().toString(), resultado.getFecha());
    }

    @Test
    void validaPuntuacionYComentarioAntesDePersistir() {
        ValoracionService service = new ValoracionService(
            mock(ValoracionRepository.class), mock(DeportistaRepository.class), mock(RutinaRepository.class));
        ValoracionRequestDTO request = new ValoracionRequestDTO();
        request.setRutinaId(1L);
        request.setPuntuacion(6);
        request.setComentario("Comentario");
        assertThrows(IllegalArgumentException.class, () -> service.crearValoracion("correo", request));

        request.setPuntuacion(5);
        request.setComentario(" ");
        assertThrows(IllegalArgumentException.class, () -> service.crearValoracion("correo", request));
    }

    @Test
    void repositorioDeUltimasValoracionesSigueAlimentandoElServicio() {
        ValoracionRepository valoracionRepo = mock(ValoracionRepository.class);
        ValoracionService service = new ValoracionService(
            valoracionRepo, mock(DeportistaRepository.class), mock(RutinaRepository.class));
        Valoracion nueva = new Valoracion();
        nueva.setIdValoracion(10L);
        when(valoracionRepo.findTop7ByDeportista_IdUsuarioOrderByFechaDesc(1L)).thenReturn(List.of(nueva));

        List<Valoracion> resultado = service.obtenerUltimasValoraciones(1L);

        assertFalse(resultado.isEmpty());
        assertEquals(10L, resultado.get(0).getIdValoracion());
    }

    @Test
    void obtieneComoMaximoLasVeinticincoRutinasMasRecientesDelDeportista() {
        DeportistaRepository deportistaRepo = mock(DeportistaRepository.class);
        RutinaRepository rutinaRepo = mock(RutinaRepository.class);
        DeportistaService service = new DeportistaService(
            deportistaRepo, mock(LimitacionRepository.class), rutinaRepo);
        when(deportistaRepo.findByCorreo("deportista@test.cl")).thenReturn(Optional.of(new Deportista()));
        List<Rutina> rutinas = java.util.stream.LongStream.iterate(50L, id -> id - 1)
            .limit(25)
            .mapToObj(id -> rutina(id, "LUNES", "NORMAL"))
            .toList();
        when(rutinaRepo.findTop25ByPlanDeportivo_Deportistas_CorreoOrderBySesionIdDesc(
            "deportista@test.cl")).thenReturn(rutinas);

        var resultado = service.obtenerRutinasRecientes("deportista@test.cl");

        assertEquals(25, resultado.size());
        assertEquals(50L, resultado.get(0).getIdRutina());
        assertEquals(26L, resultado.get(24).getIdRutina());
        verify(rutinaRepo).findTop25ByPlanDeportivo_Deportistas_CorreoOrderBySesionIdDesc(
            "deportista@test.cl");
    }

    @Test
    void deportistaSinRutinasRecibeListaVacia() {
        DeportistaRepository deportistaRepo = mock(DeportistaRepository.class);
        RutinaRepository rutinaRepo = mock(RutinaRepository.class);
        DeportistaService service = new DeportistaService(
            deportistaRepo, mock(LimitacionRepository.class), rutinaRepo);
        when(deportistaRepo.findByCorreo("sin-rutinas@test.cl")).thenReturn(Optional.of(new Deportista()));
        when(rutinaRepo.findTop25ByPlanDeportivo_Deportistas_CorreoOrderBySesionIdDesc(
            "sin-rutinas@test.cl")).thenReturn(List.of());

        assertTrue(service.obtenerRutinasRecientes("sin-rutinas@test.cl").isEmpty());
    }

    private static Limitacion limitacion(Long id, String descripcion) {
        Limitacion limitacion = new Limitacion();
        limitacion.setIdLimitacion(id);
        limitacion.setTipo("Lesion");
        limitacion.setDescripcion(descripcion);
        return limitacion;
    }

    private static Rutina rutina(Long id, String dia, String tipo) {
        Rutina rutina = new Rutina();
        rutina.setSesionId(id);
        rutina.setDia(dia);
        rutina.setTipo(tipo);
        return rutina;
    }
}
