package com.repaso.validaciones;

import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import java.util.Map;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

@DisplayName("Ejercicio 3: validar objetos anidados")
class Ejercicio3Test extends BaseWebTest {

    @Test
    @DisplayName("address.zipCode con letras -> 400")
    void zipConLetras() throws Exception {
        Map<String, Object> r = validRegistration();
        address(r).put("zipCode", "abcde");
        postJson("/api/register", r).andExpect(status().isBadRequest());
    }

    @Test
    @DisplayName("address.zipCode con 4 dígitos -> 400; con 5 -> 201")
    void zipLongitud() throws Exception {
        Map<String, Object> r = validRegistration();
        address(r).put("zipCode", "2800");
        postJson("/api/register", r).andExpect(status().isBadRequest());

        address(r).put("zipCode", "28001");
        postJson("/api/register", r).andExpect(status().isCreated());
    }

    @Test
    @DisplayName("address.city en blanco -> 400")
    void ciudadEnBlanco() throws Exception {
        Map<String, Object> r = validRegistration();
        address(r).put("city", "");
        postJson("/api/register", r).andExpect(status().isBadRequest());
    }

    @Test
    @DisplayName("address ausente -> 400 (es obligatoria)")
    void direccionAusente() throws Exception {
        Map<String, Object> r = validRegistration();
        r.remove("address");
        postJson("/api/register", r).andExpect(status().isBadRequest());
    }

    @Test
    @DisplayName("El error se reporta con el nombre 'address.zipCode' (requiere el Ejercicio 2)")
    void nombreDelCampo() throws Exception {
        Map<String, Object> r = validRegistration();
        address(r).put("zipCode", "xx");
        postJson("/api/register", r)
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.errors['address.zipCode']").isNotEmpty());
    }
}
