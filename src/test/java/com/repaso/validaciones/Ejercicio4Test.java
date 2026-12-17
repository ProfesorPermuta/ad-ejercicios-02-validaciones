package com.repaso.validaciones;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

@DisplayName("Ejercicio 4: validar @PathVariable y @RequestParam")
class Ejercicio4Test extends BaseWebTest {

    @Test
    @DisplayName("GET /api/users/5 -> 200")
    void idValido() throws Exception {
        mvc.perform(get("/api/users/5"))
                .andExpect(status().isOk())
                .andExpect(content().string("Usuario 5"));
    }

    @Test
    @DisplayName("GET /api/users/0 -> 400 con un JSON de errores")
    void idCero() throws Exception {
        mvc.perform(get("/api/users/0"))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.errors").isMap())
                .andExpect(jsonPath("$.errors").isNotEmpty());
    }

    @Test
    @DisplayName("GET /api/users/-5 -> 400 con un JSON de errores")
    void idNegativo() throws Exception {
        mvc.perform(get("/api/users/-5"))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.errors").isMap())
                .andExpect(jsonPath("$.errors").isNotEmpty());
    }

    @Test
    @DisplayName("GET /api/users?page=0 -> 200")
    void paginaValida() throws Exception {
        mvc.perform(get("/api/users").param("page", "0"))
                .andExpect(status().isOk())
                .andExpect(content().string("Página 0"));
    }

    @Test
    @DisplayName("GET /api/users?page=-1 -> 400 con un JSON de errores")
    void paginaNegativa() throws Exception {
        mvc.perform(get("/api/users").param("page", "-1"))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.errors").isMap())
                .andExpect(jsonPath("$.errors").isNotEmpty());
    }
}
