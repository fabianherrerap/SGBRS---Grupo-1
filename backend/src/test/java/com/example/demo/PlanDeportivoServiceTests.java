package com.example.demo;

import com.example.demo.dto.PlanDeportivoPreparacionDTO;
import com.example.demo.dto.PlanDeportivoreqDTO;
import com.example.demo.dto.RutinaDTO;
import com.example.demo.entities.Deportista;
import com.example.demo.entities.Ejercicio;
import com.example.demo.entities.Limitacion;
import com.example.demo.entities.PlanDeportivo;
import com.example.demo.entities.Rutina;
import com.example.demo.entities.Valoracion;
import com.example.demo.repositories.PlanDeportivoRepository;
import com.example.demo.services.DeportistaService;
import com.example.demo.services.EjercicioService;
import com.example.demo.services.PlanDeportivoService;
import com.example.demo.services.RutinaService;
import com.example.demo.services.ValoracionService;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.time.LocalDate;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.inOrder;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

class PlanDeportivoServiceTests {

    private static final List<String> DIAS_ENTRENAMIENTO = List.of(
        "LUNES", "MARTES", "MIERCOLES", "JUEVES", "VIERNES"
    );

    @Test
    void usaDescripcionDeLaLesionComoFiltro() {
        Dependencias dependencias = new Dependencias();
        Deportista deportista = mock(Deportista.class);
        Limitacion lesion = new Limitacion();
        lesion.setTipo("Lesion");
        lesion.setDescripcion("Rodilla");
        when(deportista.getLesion()).thenReturn(lesion);
        List<Ejercicio> ejercicios = List.of(new Ejercicio());
        dependencias.preparar(deportista, ejercicios, "Rodilla");

        PlanDeportivoPreparacionDTO resultado = dependencias.service.obtenerDatosFichaDeportista(1L);

        verify(dependencias.ejercicioService).obtenerEjerciciosPorLesion("Rodilla");
        assertEquals(1, resultado.getEjerciciosFiltrados().size());
    }

    @Test
    void pasaNullCuandoElDeportistaNoTieneLesion() {
        Dependencias dependencias = new Dependencias();
        Deportista deportista = mock(Deportista.class);
        List<Ejercicio> ejercicios = List.of(new Ejercicio());
        dependencias.preparar(deportista, ejercicios, null);

        PlanDeportivoPreparacionDTO resultado = dependencias.service.obtenerDatosFichaDeportista(1L);

        verify(dependencias.ejercicioService).obtenerEjerciciosPorLesion(null);
        assertEquals(1, resultado.getEjerciciosFiltrados().size());
    }

    @Test
    void conservaHistorialYLasSieteValoracionesEnElOrdenRecibido() {
        Dependencias dependencias = new Dependencias();
        Deportista deportista = mock(Deportista.class);
        when(dependencias.deportistaService.obtenerPerfilConLimitaciones(1L)).thenReturn(deportista);

        PlanDeportivo plan = new PlanDeportivo();
        plan.setId(41L);
        plan.setEntrenadorId(9L);
        plan.setEstado("ACTIVO");
        when(dependencias.planRepository.findByDeportistas_IdUsuario(1L)).thenReturn(List.of(plan));

        List<Valoracion> valoraciones = new ArrayList<>();
        for (int i = 0; i < 7; i++) {
            Valoracion valoracion = new Valoracion();
            valoracion.setIdValoracion((long) (i + 1));
            valoracion.setPuntuacion(5 - (i % 5));
            valoracion.setComentario("Valoración " + (i + 1));
            valoracion.setFecha(LocalDate.of(2026, 8, 17).minusDays(i));
            valoraciones.add(valoracion);
        }
        when(dependencias.valoracionService.obtenerUltimasValoraciones(1L)).thenReturn(valoraciones);
        when(dependencias.ejercicioService.obtenerEjerciciosPorLesion(null)).thenReturn(List.of());

        PlanDeportivoPreparacionDTO resultado = dependencias.service.obtenerDatosFichaDeportista(1L);

        assertEquals(1, resultado.getHistorialPlanes().size());
        assertEquals(41L, resultado.getHistorialPlanes().get(0).getId());
        assertEquals(7, resultado.getValoracionesRecientes().size());
        assertEquals("2026-08-17", resultado.getValoracionesRecientes().get(0).getFecha());
        assertEquals("2026-08-11", resultado.getValoracionesRecientes().get(6).getFecha());
    }

    @Test
    void aceptaPlanConDosDescansosYCincoDiasConCincoVariantes() {
        Dependencias dependencias = new Dependencias();
        prepararPersistencia(dependencias);
        PlanDeportivoreqDTO request = requestValido();

        dependencias.service.generarYAsignarPlan(request);

        verify(dependencias.rutinaService, times(25)).guardarRutina(any(Rutina.class));
        assertEquals(25, request.getRutinas().getRutinas().size());
        assertEquals(Set.copyOf(DIAS_ENTRENAMIENTO), request.getRutinas().getRutinas().stream()
            .map(Rutina::getDia).collect(java.util.stream.Collectors.toSet()));
    }

    @Test
    void rechazaUnoOTresDiasDeDescanso() {
        Dependencias dependencias = new Dependencias();
        for (List<String> descansos : List.of(List.of("SABADO"), List.of("VIERNES", "SABADO", "DOMINGO"))) {
            PlanDeportivoreqDTO request = requestValido();
            request.setDiasDescanso(descansos);
            assertThrows(IllegalArgumentException.class, () -> dependencias.service.generarYAsignarPlan(request));
        }
    }

    @Test
    void rechazaDiasDeDescansoDuplicados() {
        Dependencias dependencias = new Dependencias();
        PlanDeportivoreqDTO request = requestValido();
        request.setDiasDescanso(List.of("SABADO", "SABADO"));

        IllegalArgumentException error = assertThrows(
            IllegalArgumentException.class, () -> dependencias.service.generarYAsignarPlan(request)
        );
        assertTrue(error.getMessage().contains("distintos"));
    }

    @Test
    void rechazaDiaInvalido() {
        Dependencias dependencias = new Dependencias();
        PlanDeportivoreqDTO request = requestValido();
        request.getRutinas().getRutinas().get(0).setDia("FERIADO");

        IllegalArgumentException error = assertThrows(
            IllegalArgumentException.class, () -> dependencias.service.generarYAsignarPlan(request)
        );
        assertTrue(error.getMessage().contains("día válido"));
    }

    @Test
    void rechazaRutinaEnDiaDeDescansoYMasDeCincoDiasDeEntrenamiento() {
        Dependencias dependencias = new Dependencias();
        PlanDeportivoreqDTO request = requestValido();
        request.getRutinas().getRutinas().get(0).setDia("SABADO");

        IllegalArgumentException error = assertThrows(
            IllegalArgumentException.class, () -> dependencias.service.generarYAsignarPlan(request)
        );
        assertTrue(error.getMessage().contains("descanso"));
    }

    @Test
    void rechazaVeinticuatroOVeintiseisRutinas() {
        Dependencias dependencias = new Dependencias();
        PlanDeportivoreqDTO con24 = requestValido();
        con24.getRutinas().getRutinas().remove(0);
        PlanDeportivoreqDTO con26 = requestValido();
        con26.getRutinas().getRutinas().add(rutina("LUNES", "NORMAL", ejercicio("Fuerza")));

        assertThrows(IllegalArgumentException.class, () -> dependencias.service.generarYAsignarPlan(con24));
        assertThrows(IllegalArgumentException.class, () -> dependencias.service.generarYAsignarPlan(con26));
    }

    @Test
    void rechazaDistribucionIncorrectaDentroDeUnDia() {
        Dependencias dependencias = new Dependencias();
        PlanDeportivoreqDTO request = requestValido();
        request.getRutinas().getRutinas().stream()
            .filter(rutina -> "LUNES".equals(rutina.getDia()) && "NORMAL".equals(rutina.getTipo()))
            .findFirst().orElseThrow().setTipo("OCUPADO");

        IllegalArgumentException error = assertThrows(
            IllegalArgumentException.class, () -> dependencias.service.generarYAsignarPlan(request)
        );
        assertTrue(error.getMessage().contains("1 rutina NORMAL"));
    }

    @Test
    void rechazaMenosDeCincoDiasDeEntrenamientoAunqueHayaVeinticincoRutinas() {
        Dependencias dependencias = new Dependencias();
        PlanDeportivoreqDTO request = requestValido();
        request.getRutinas().getRutinas().stream()
            .filter(rutina -> "VIERNES".equals(rutina.getDia()))
            .forEach(rutina -> rutina.setDia("JUEVES"));

        IllegalArgumentException error = assertThrows(
            IllegalArgumentException.class, () -> dependencias.service.generarYAsignarPlan(request)
        );
        assertTrue(error.getMessage().contains("exactamente 5 días"));
    }

    @Test
    void rechazaRutinaOcupadoMayorA30Minutos() {
        Dependencias dependencias = new Dependencias();
        PlanDeportivoreqDTO request = requestValido();
        Rutina ocupada = request.getRutinas().getRutinas().stream()
            .filter(rutina -> "OCUPADO".equals(rutina.getTipo())).findFirst().orElseThrow();
        Ejercicio ejercicioLargo = ocupada.getEjercicios().iterator().next();
        when(dependencias.ejercicioService.obtenerDuracionTotalEnSegundos(ejercicioLargo)).thenReturn(1801);

        IllegalArgumentException error = assertThrows(
            IllegalArgumentException.class, () -> dependencias.service.generarYAsignarPlan(request)
        );
        assertTrue(error.getMessage().contains("30 minutos"));
    }

    @Test
    void rechazaEjercicioNoPermitidoEnIntensidadBaja() {
        Dependencias dependencias = new Dependencias();
        PlanDeportivoreqDTO request = requestValido();
        Rutina baja = request.getRutinas().getRutinas().stream()
            .filter(rutina -> "INTENSIDAD BAJA".equals(rutina.getTipo())).findFirst().orElseThrow();
        baja.setEjercicios(new HashSet<>(List.of(ejercicio("Fuerza"))));

        IllegalArgumentException error = assertThrows(
            IllegalArgumentException.class, () -> dependencias.service.generarYAsignarPlan(request)
        );
        assertTrue(error.getMessage().contains("intensidad baja"));
    }

    @Test
    void guardaPrimeroElPlanYLuegoVeinticincoRutinasConDiaYMultiplesEjercicios() {
        Dependencias dependencias = new Dependencias();
        prepararPersistencia(dependencias);
        PlanDeportivoreqDTO request = requestValido();
        Rutina normal = request.getRutinas().getRutinas().get(0);
        normal.getEjercicios().add(ejercicio("Cardio"));

        dependencias.service.generarYAsignarPlan(request);

        var orden = inOrder(dependencias.planRepository, dependencias.rutinaService);
        orden.verify(dependencias.planRepository).save(any(PlanDeportivo.class));
        orden.verify(dependencias.rutinaService, times(25)).guardarRutina(any(Rutina.class));
        for (Rutina rutina : request.getRutinas().getRutinas()) {
            assertEquals(99L, rutina.getPlanDeportivo().getId());
            assertTrue(DIAS_ENTRENAMIENTO.contains(rutina.getDia()));
        }
        assertEquals(2, normal.getEjercicios().size());
    }

    private static void prepararPersistencia(Dependencias dependencias) {
        when(dependencias.deportistaService.sobtenerPerfilPorId(1L)).thenReturn(new Deportista());
        when(dependencias.planRepository.save(any(PlanDeportivo.class))).thenAnswer(invocacion -> {
            PlanDeportivo plan = invocacion.getArgument(0);
            plan.setId(99L);
            return plan;
        });
    }

    private static PlanDeportivoreqDTO requestValido() {
        List<Rutina> rutinas = new ArrayList<>();
        for (String dia : DIAS_ENTRENAMIENTO) {
            rutinas.add(rutina(dia, "NORMAL", ejercicio("Fuerza")));
            rutinas.add(rutina(dia, "INTENSIDAD BAJA", ejercicio("Movilidad")));
            rutinas.add(rutina(dia, "OCUPADO", ejercicio("Cardio")));
            rutinas.add(rutina(dia, "OCUPADO", ejercicio("Cardio")));
            rutinas.add(rutina(dia, "OCUPADO", ejercicio("Cardio")));
        }
        return new PlanDeportivoreqDTO(
            1L, 1L, "VALIDO", List.of("SABADO", "DOMINGO"), new RutinaDTO(rutinas, 0)
        );
    }

    private static Rutina rutina(String dia, String tipo, Ejercicio... ejercicios) {
        Rutina rutina = new Rutina();
        rutina.setDia(dia);
        rutina.setTipo(tipo);
        rutina.setEjercicios(new HashSet<>(List.of(ejercicios)));
        return rutina;
    }

    private static Ejercicio ejercicio(String tipo) {
        Ejercicio ejercicio = new Ejercicio();
        ejercicio.setTipo(tipo);
        return ejercicio;
    }

    private static class Dependencias {
        private final DeportistaService deportistaService = mock(DeportistaService.class);
        private final EjercicioService ejercicioService = mock(EjercicioService.class);
        private final ValoracionService valoracionService = mock(ValoracionService.class);
        private final PlanDeportivoRepository planRepository = mock(PlanDeportivoRepository.class);
        private final RutinaService rutinaService = mock(RutinaService.class);
        private final PlanDeportivoService service = new PlanDeportivoService(
            deportistaService, ejercicioService, valoracionService, planRepository, rutinaService
        );

        private void preparar(Deportista deportista, List<Ejercicio> ejercicios, String filtro) {
            when(deportistaService.obtenerPerfilConLimitaciones(1L)).thenReturn(deportista);
            when(planRepository.findByDeportistas_IdUsuario(1L)).thenReturn(List.of());
            when(valoracionService.obtenerUltimasValoraciones(1L)).thenReturn(List.of());
            when(ejercicioService.obtenerEjerciciosPorLesion(filtro)).thenReturn(ejercicios);
        }
    }
}
