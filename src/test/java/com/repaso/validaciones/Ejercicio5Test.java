package com.repaso.validaciones;

import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import java.util.LinkedHashMap;
import java.util.Map;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

@DisplayName("Ejercicio 5: validación manual con if en el controller")
class Ejercicio5Test extends BaseWebTest {

    private Map<String, Object> event(String name, String start, String end) {
        Map<String, Object> m = new LinkedHashMap<>();
        m.put("name", name);
        m.put("startDate", start);
        m.put("endDate", end);
        return m;
    }

    @Test
    @DisplayName("Evento con fechas coherentes -> 201 y se devuelve el evento")
    void valido() throws Exception {
        postJson("/api/events", event("Jornadas", "2027-03-01", "2027-03-05"))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.name").value("Jornadas"))
                .andExpect(jsonPath("$.endDate").value("2027-03-05"));
    }

    @Test
    @DisplayName("Un evento de un solo día (inicio = fin) es válido")
    void mismoDia() throws Exception {
        postJson("/api/events", event("Charla", "2027-03-01", "2027-03-01"))
                .andExpect(status().isCreated());
    }

    @Test
    @DisplayName("Fin anterior al inicio -> 400 con {\"endDate\": \"...\"}")
    void finAntesQueInicio() throws Exception {
        postJson("/api/events", event("Jornadas", "2027-03-05", "2027-03-01"))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.endDate").isString())
                .andExpect(jsonPath("$.endDate").isNotEmpty());
    }

    @Test
    @DisplayName("Nombre vacío -> 400 (el DTO ya trae sus anotaciones: usa @Valid también aquí)")
    void nombreVacio() throws Exception {
        postJson("/api/events", event("", "2027-03-01", "2027-03-05"))
                .andExpect(status().isBadRequest());
    }

    @Test
    @DisplayName("Sin fecha de inicio -> 400 (y sin NullPointerException en tu if)")
    void sinFechaInicio() throws Exception {
        Map<String, Object> e = event("Jornadas", "2027-03-01", "2027-03-05");
        e.remove("startDate");
        postJson("/api/events", e).andExpect(status().isBadRequest());
    }
}
