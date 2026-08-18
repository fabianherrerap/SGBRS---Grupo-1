package com.example.demo;

import com.example.demo.dto.DeportistaPreparacionDTO;
import com.example.demo.dto.EjercicioPreparacionDTO;
import com.example.demo.dto.LimitacionPreparacionDTO;
import com.example.demo.dto.PlanDeportivoPreparacionDTO;
import com.example.demo.dto.PlanDeportivoResumenDTO;
import com.example.demo.dto.ValoracionResumenDTO;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class PlanDeportivoPreparacionSerializationTests {

    /**
     * Prueba de serialización de un contrato plano sin relaciones JPA ni datos sensibles
     * @throws Exception
     */
    @Test
    void serializaContratoPlanoSinRelacionesJpaNiDatosSensibles() throws Exception {
        LimitacionPreparacionDTO lesion = new LimitacionPreparacionDTO(5L, "Lesion", "Rodilla", "Baja");
        DeportistaPreparacionDTO deportista = new DeportistaPreparacionDTO(
            1L, "Deportista", "Prueba", 25, "Masculino", 1.75F, 70.5F,
            "Intermedio", 8, List.of(lesion), lesion, null
        );
        
        PlanDeportivoPreparacionDTO respuesta = new PlanDeportivoPreparacionDTO(
            deportista,
            List.of(new PlanDeportivoResumenDTO(10L, 2L, "VALIDO")),
            List.of(new ValoracionResumenDTO(30L, 5, "Rutina adecuada", "2026-08-01", 20L)),
            List.of(new EjercicioPreparacionDTO(
                40L, "Sentadilla", "Descripción", "Fuerza", "Rodilla",
                3, 12, null, null, "Ninguno"
            ))
        );

        String json = new ObjectMapper().findAndRegisterModules().writeValueAsString(respuesta);

        assertTrue(json.contains("\"infoDeportista\""));
        assertTrue(json.contains("\"historialPlanes\""));
        assertTrue(json.contains("\"valoracionesRecientes\""));
        assertTrue(json.contains("\"ejerciciosFiltrados\""));
        assertTrue(json.contains("\"nombreUsuario\":\"Deportista\""));
        assertTrue(json.contains("\"pesoKg\":70.5"));
        assertTrue(json.contains("\"lesion\":{\"idLimitacion\":5,\"tipo\":\"Lesion\",\"descripcion\":\"Rodilla\",\"severidad\":\"Baja\"}"));
        assertTrue(json.contains("\"Sentadilla\""));
        assertFalse(json.contains("contrasena"));
        assertFalse(json.contains("nutricionista"));
        assertFalse(json.contains("\"planes\""));
        assertFalse(json.contains("\"deportistas\""));
        assertFalse(json.contains("\"planDeportivo\""));
    }
}
