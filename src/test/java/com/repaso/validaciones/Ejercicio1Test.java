package com.repaso.validaciones;

import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import java.util.Map;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

@DisplayName("Ejercicio 1: validar el @RequestBody con @Valid")
class Ejercicio1Test extends BaseWebTest {

    @Test
    @DisplayName("Un registro válido devuelve 201")
    void valido() throws Exception {
        postJson("/api/register", validRegistration())
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.username").value("ana"))
                .andExpect(jsonPath("$.password").doesNotExist());
    }

    @Test
    @DisplayName("username de 2 caracteres -> 400 (mínimo 3)")
    void usernameCorto() throws Exception {
        Map<String, Object> r = validRegistration();
        r.put("username", "ab");
        postJson("/api/register", r).andExpect(status().isBadRequest());
    }

    @Test
    @DisplayName("username de 21 caracteres -> 400 (máximo 20)")
    void usernameLargo() throws Exception {
        Map<String, Object> r = validRegistration();
        r.put("username", "a".repeat(21));
        postJson("/api/register", r).andExpect(status().isBadRequest());
    }

    @Test
    @DisplayName("username en blanco -> 400")
    void usernameEnBlanco() throws Exception {
        Map<String, Object> r = validRegistration();
        r.put("username", "   ");
        postJson("/api/register", r).andExpect(status().isBadRequest());
    }

    @Test
    @DisplayName("username ausente (null) -> 400")
    void usernameNull() throws Exception {
        Map<String, Object> r = validRegistration();
        r.remove("username");
        postJson("/api/register", r).andExpect(status().isBadRequest());
    }

    @Test
    @DisplayName("email con formato incorrecto -> 400")
    void emailMalo() throws Exception {
        Map<String, Object> r = validRegistration();
        r.put("email", "esto-no-es-un-email");
        postJson("/api/register", r).andExpect(status().isBadRequest());
    }

    @Test
    @DisplayName("email ausente -> 400 (es obligatorio)")
    void emailAusente() throws Exception {
        Map<String, Object> r = validRegistration();
        r.remove("email");
        postJson("/api/register", r).andExpect(status().isBadRequest());
    }

    @Test
    @DisplayName("age = 17 -> 400; age = 18 -> 201")
    void edad() throws Exception {
        Map<String, Object> r = validRegistration();
        r.put("age", 17);
        postJson("/api/register", r).andExpect(status().isBadRequest());

        r.put("age", 18);
        postJson("/api/register", r).andExpect(status().isCreated());
    }

    @Test
    @DisplayName("age ausente -> 400 (es obligatoria)")
    void edadAusente() throws Exception {
        Map<String, Object> r = validRegistration();
        r.remove("age");
        postJson("/api/register", r).andExpect(status().isBadRequest());
    }

    @Test
    @DisplayName("password de 7 caracteres -> 400; de 8 -> 201")
    void password() throws Exception {
        Map<String, Object> r = validRegistration();
        r.put("password", "1234567");
        postJson("/api/register", r).andExpect(status().isBadRequest());

        r.put("password", "12345678");
        postJson("/api/register", r).andExpect(status().isCreated());
    }
}
