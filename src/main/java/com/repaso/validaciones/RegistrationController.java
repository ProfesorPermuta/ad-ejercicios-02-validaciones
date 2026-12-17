package com.repaso.validaciones;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/register")
public class RegistrationController {

    // TODO Ejercicio 1: haz que se valide el body antes de entrar en el método
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public RegistrationResponse register(@RequestBody RegistrationRequest request) {
        return RegistrationResponse.from(request);
    }
}
