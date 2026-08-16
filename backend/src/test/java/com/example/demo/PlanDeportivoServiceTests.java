package com.example.demo;

import com.example.demo.dto.PlanDeportivoPreparacionDTO;
import com.example.demo.dto.PlanDeportivoreqDTO;
import com.example.demo.dto.RutinaDTO;
import com.example.demo.entities.Deportista;
import com.example.demo.entities.Ejercicio;
import com.example.demo.entities.Limitacion;
import com.example.demo.entities.PlanDeportivo;
import com.example.demo.entities.Rutina;
import com.example.demo.repositories.PlanDeportivoRepository;
import com.example.demo.services.DeportistaService;
import com.example.demo.services.EjercicioService;
import com.example.demo.services.PlanDeportivoService;
import com.example.demo.services.RutinaService;
import com.example.demo.services.ValoracionService;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.HashSet;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.inOrder;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

class PlanDeportivoServiceTests {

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
        assertSame(ejercicios, resultado.getEjerciciosFiltrados());
    }

    @Test
    void pasaNullCuandoElDeportistaNoTieneLesion() {
        Dependencias dependencias = new Dependencias();
        Deportista deportista = mock(Deportista.class);
        List<Ejercicio> ejercicios = List.of(new Ejercicio());
        dependencias.preparar(deportista, ejercicios, null);

        PlanDeportivoPreparacionDTO resultado = dependencias.service.obtenerDatosFichaDeportista(1L);

        verify(dependencias.ejercicioService).obtenerEjerciciosPorLesion(null);
        assertSame(ejercicios, resultado.getEjerciciosFiltrados());
    }

    @Test
    void rechazaUnaComposicionDistintaDeUnaNormalUnaBajaYTresOcupado() {
        Dependencias dependencias = new Dependencias();
        PlanDeportivoreqDTO request = requestConRutinas(List.of(
            rutina("NORMAL", ejercicio("Fuerza")),
            rutina("NORMAL", ejercicio("Fuerza")),
            rutina("INTENSIDAD BAJA", ejercicio("Movilidad")),
            rutina("OCUPADO", ejercicio("Cardio")),
            rutina("OCUPADO", ejercicio("Cardio"))
        ));

        IllegalArgumentException error = assertThrows(
            IllegalArgumentException.class,
            () -> dependencias.service.generarYAsignarPlan(request)
        );

        assertTrue(error.getMessage().contains("1 rutina NORMAL"));
    }

    @Test
    void rechazaRutinaOcupadoMayorA30Minutos() {
        Dependencias dependencias = new Dependencias();
        Ejercicio ejercicioLargo = ejercicio("Cardio");
        when(dependencias.ejercicioService.obtenerDuracionTotalEnSegundos(ejercicioLargo)).thenReturn(1801);
        PlanDeportivoreqDTO request = requestConRutinas(List.of(
            rutina("NORMAL", ejercicio("Fuerza")),
            rutina("INTENSIDAD BAJA", ejercicio("Movilidad")),
            rutina("OCUPADO", ejercicioLargo),
            rutina("OCUPADO", ejercicio("Cardio")),
            rutina("OCUPADO", ejercicio("Cardio"))
        ));

        IllegalArgumentException error = assertThrows(
            IllegalArgumentException.class,
            () -> dependencias.service.generarYAsignarPlan(request)
        );

        assertTrue(error.getMessage().contains("30 minutos"));
    }

    @Test
    void rechazaEjercicioNoPermitidoEnIntensidadBaja() {
        Dependencias dependencias = new Dependencias();
        PlanDeportivoreqDTO request = requestConRutinas(List.of(
            rutina("NORMAL", ejercicio("Fuerza")),
            rutina("INTENSIDAD BAJA", ejercicio("Fuerza")),
            rutina("OCUPADO", ejercicio("Cardio")),
            rutina("OCUPADO", ejercicio("Cardio")),
            rutina("OCUPADO", ejercicio("Cardio"))
        ));

        IllegalArgumentException error = assertThrows(
            IllegalArgumentException.class,
            () -> dependencias.service.generarYAsignarPlan(request)
        );

        assertTrue(error.getMessage().contains("intensidad baja"));
    }

    @Test
    void guardaPrimeroElPlanYLuegoCincoRutinasConMultiplesEjercicios() {
        Dependencias dependencias = new Dependencias();
        Deportista deportista = new Deportista();
        when(dependencias.deportistaService.sobtenerPerfilPorId(1L)).thenReturn(deportista);
        when(dependencias.planRepository.save(any(PlanDeportivo.class))).thenAnswer(invocacion -> {
            PlanDeportivo plan = invocacion.getArgument(0);
            plan.setId(99L);
            return plan;
        });

        Rutina normal = rutina("NORMAL", ejercicio("Fuerza"), ejercicio("Cardio"));
        PlanDeportivoreqDTO request = requestConRutinas(List.of(
            normal,
            rutina("INTENSIDAD BAJA", ejercicio("Movilidad")),
            rutina("OCUPADO", ejercicio("Cardio")),
            rutina("OCUPADO", ejercicio("Cardio")),
            rutina("OCUPADO", ejercicio("Cardio"))
        ));

        dependencias.service.generarYAsignarPlan(request);

        var orden = inOrder(dependencias.planRepository, dependencias.rutinaService);
        orden.verify(dependencias.planRepository).save(any(PlanDeportivo.class));
        orden.verify(dependencias.rutinaService, times(5)).guardarRutina(any(Rutina.class));
        for (Rutina rutina : request.getRutinas().getRutinas()) {
            assertEquals(99L, rutina.getPlanDeportivo().getId());
        }
        assertEquals(2, normal.getEjercicios().size());
    }

    private static PlanDeportivoreqDTO requestConRutinas(List<Rutina> rutinas) {
        return new PlanDeportivoreqDTO(1L, 1L, "VALIDO", new RutinaDTO(rutinas, 0));
    }

    private static Rutina rutina(String tipo, Ejercicio... ejercicios) {
        Rutina rutina = new Rutina();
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
            deportistaService,
            ejercicioService,
            valoracionService,
            planRepository,
            rutinaService
        );

        private void preparar(Deportista deportista, List<Ejercicio> ejercicios, String filtro) {
            when(deportistaService.sobtenerPerfilPorId(1L)).thenReturn(deportista);
            when(planRepository.findByDeportistas_IdUsuario(1L)).thenReturn(List.of());
            when(valoracionService.obtenerUltimasValoraciones(1L)).thenReturn(List.of());
            when(ejercicioService.obtenerEjerciciosPorLesion(filtro)).thenReturn(ejercicios);
        }
    }
}
