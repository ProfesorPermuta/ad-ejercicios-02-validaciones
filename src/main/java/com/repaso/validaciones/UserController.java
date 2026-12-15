package com.repaso.validaciones;

import org.springframework.web.bind.annotation.*;

/**
 * EJERCICIO 4: valida los parámetros simples.
 *   id   -> debe ser positivo (> 0)
 *   page -> no puede ser negativo (>= 0)
 */
@RestController
@RequestMapping("/api/users")
public class UserController {

    @GetMapping("/{id}")
    public String get(@PathVariable Long id) {
        return "Usuario " + id;
    }

    @GetMapping
    public String list(@RequestParam(defaultValue = "0") int page) {
        return "Página " + page;
    }
}
