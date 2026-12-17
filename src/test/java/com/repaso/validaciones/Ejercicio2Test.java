package com.repaso.validaciones;

import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import java.util.Map;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

@DisplayName("Ejercicio 2: respuesta de error con un mensaje por campo")
class Ejercicio2Test extends BaseWebTest {

    @Test
    @DisplayName("Con varios campos inválidos, el JSON trae un mensaje para cada uno")
    void variosErrores() throws Exception {
        Map<String, Object> r = validRegistration();
        r.put("username", "ab");
        r.put("email", "malo");
        r.put("age", 10);
        r.put("password", "123");

        postJson("/api/register", r)
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.errors.username").isString())
                .andExpect(jsonPath("$.errors.username").isNotEmpty())
                .andExpect(jsonPath("$.errors.email").isNotEmpty())
                .andExpect(jsonPath("$.errors.age").isNotEmpty())
                .andExpect(jsonPath("$.errors.password").isNotEmpty());
    }

    @Test
    @DisplayName("Solo aparecen los campos que fallan")
    void soloLosQueFallan() throws Exception {
        Map<String, Object> r = validRegistration();
        r.put("email", "malo");

        postJson("/api/register", r)
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.errors.email").isNotEmpty())
                .andExpect(jsonPath("$.errors.username").doesNotExist())
                .andExpect(jsonPath("$.errors.age").doesNotExist())
                .andExpect(jsonPath("$.errors.password").doesNotExist());
    }

    @Test
    @DisplayName("Los mensajes los define cada anotación (message = ...), no son el texto por defecto")
    void mensajesPersonalizados() throws Exception {
        Map<String, Object> r = validRegistration();
        r.put("age", 10);

        postJson("/api/register", r)
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.errors.age").value(org.hamcrest.Matchers.not("must be greater than or equal to 18")));
    }
}
