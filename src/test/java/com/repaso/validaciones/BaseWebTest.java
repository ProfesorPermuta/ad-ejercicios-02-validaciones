package com.repaso.validaciones;

import java.util.LinkedHashMap;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.ResultActions;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;

import com.fasterxml.jackson.databind.ObjectMapper;

/** Base común de los tests. NO MODIFICAR. */
@SpringBootTest
@AutoConfigureMockMvc
abstract class BaseWebTest {

    @Autowired
    protected MockMvc mvc;

    @Autowired
    protected ObjectMapper om;

    /** Un registro completamente válido. Cada test cambia solo lo que quiere probar. */
    protected Map<String, Object> validRegistration() {
        Map<String, Object> address = new LinkedHashMap<>();
        address.put("city", "Madrid");
        address.put("zipCode", "28001");

        Map<String, Object> m = new LinkedHashMap<>();
        m.put("username", "ana");
        m.put("email", "ana@mail.com");
        m.put("age", 30);
        m.put("password", "12345678");
        m.put("address", address);
        return m;
    }

    protected ResultActions postJson(String url, Object body) throws Exception {
        return mvc.perform(MockMvcRequestBuilders.post(url)
                .contentType(MediaType.APPLICATION_JSON)
                .content(om.writeValueAsString(body)));
    }

    @SuppressWarnings("unchecked")
    protected Map<String, Object> address(Map<String, Object> registration) {
        return (Map<String, Object>) registration.get("address");
    }
}
