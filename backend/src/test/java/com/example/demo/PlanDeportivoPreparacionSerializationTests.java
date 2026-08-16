package com.example.demo;

import com.example.demo.dto.PlanDeportivoPreparacionDTO;
import com.example.demo.entities.Deportista;
import com.example.demo.entities.Ejercicio;
import com.example.demo.entities.Limitacion;
import com.example.demo.entities.PlanDeportivo;
import com.example.demo.entities.Rutina;
import com.example.demo.entities.Valoracion;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.test.util.ReflectionTestUtils;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class PlanDeportivoPreparacionSerializationTests {

    @Test
    void serializaRespuestaSinRecorrerRelacionesInversas() throws Exception {
        Deportista deportista = new Deportista();
        deportista.setIdUsuario(1L);
        deportista.setNombreUsuario("Deportista");
        deportista.setApellidoUsuario("Prueba");
        deportista.setContrasena("secreto");
        ReflectionTestUtils.setField(deportista, "nombre", "Deportista Prueba");
        ReflectionTestUtils.setField(deportista, "edad", 25);
        ReflectionTestUtils.setField(deportista, "nivelFisico", "Intermedio");
        ReflectionTestUtils.setField(deportista, "pesoKG", 70.5F);
        ReflectionTestUtils.setField(deportista, "altura", 1.75F);
        ReflectionTestUtils.setField(deportista, "rachaActual", 8);

        Limitacion lesion = new Limitacion();
        lesion.setIdLimitacion(5L);
        lesion.setTipo("Lesion");
        lesion.setDescripcion("Rodilla");
        lesion.setSeveridad("Baja");
        lesion.setDeportistas(Set.of(deportista));
        ReflectionTestUtils.setField(deportista, "limitaciones", Set.of(lesion));
        ReflectionTestUtils.setField(deportista, "planes", new HashSet<PlanDeportivo>());
        ReflectionTestUtils.setField(deportista, "valoraciones", new HashSet<Valoracion>());

        PlanDeportivo plan = new PlanDeportivo();
        plan.setId(10L);
        plan.setEstado("VALIDO");
        plan.getDeportistas().add(deportista);

        Rutina rutina = new Rutina();
        rutina.setSesionId(20L);
        rutina.setTipo("NORMAL");
        rutina.setPlanDeportivo(plan);
        ReflectionTestUtils.setField(rutina, "valoraciones", new HashSet<Valoracion>());

        Valoracion valoracion = new Valoracion();
        valoracion.setIdValoracion(30L);
        valoracion.setPuntuacion(5);
        valoracion.setDeportista(deportista);
        valoracion.setRutina(rutina);

        Ejercicio ejercicio = new Ejercicio();
        ejercicio.setIdEjercicio(40L);
        ejercicio.setNombre("Sentadilla");

        String json = new ObjectMapper().findAndRegisterModules().writeValueAsString(
            new PlanDeportivoPreparacionDTO(
                deportista,
                List.of(plan),
                List.of(valoracion),
                List.of(ejercicio)
            )
        );

        assertTrue(json.contains("\"infoDeportista\""));
        assertTrue(json.contains("\"historialPlanes\""));
        assertTrue(json.contains("\"valoracionesRecientes\""));
        assertTrue(json.contains("\"ejerciciosFiltrados\""));
        assertTrue(json.contains("\"Sentadilla\""));
        assertTrue(json.contains("\"nombre\":\"Deportista Prueba\""));
        assertTrue(json.contains("\"edad\":25"));
        assertTrue(json.contains("\"nivelFisico\":\"Intermedio\""));
        assertTrue(json.contains("\"pesoKG\":70.5"));
        assertTrue(json.contains("\"altura\":1.75"));
        assertTrue(json.contains("\"rachaActual\":8"));
        assertTrue(json.contains("\"lesion\":{\"idLimitacion\":5,\"tipo\":\"Lesion\",\"descripcion\":\"Rodilla\",\"severidad\":\"Baja\"}"));
        assertFalse(json.contains("contrasena"));
        assertFalse(json.contains("secreto"));
        assertFalse(json.contains("\"deportistas\""));
        assertFalse(json.contains("\"planDeportivo\""));
    }
}
