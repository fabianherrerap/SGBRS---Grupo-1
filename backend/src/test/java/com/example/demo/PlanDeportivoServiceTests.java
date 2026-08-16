package com.example.demo;

import com.example.demo.dto.PlanDeportivoPreparacionDTO;
import com.example.demo.entities.Deportista;
import com.example.demo.entities.Ejercicio;
import com.example.demo.entities.Limitacion;
import com.example.demo.repositories.PlanDeportivoRepository;
import com.example.demo.services.DeportistaService;
import com.example.demo.services.EjercicioService;
import com.example.demo.services.PlanDeportivoService;
import com.example.demo.services.RutinaService;
import com.example.demo.services.ValoracionService;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertSame;
import static org.mockito.Mockito.mock;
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
