package com.repaso.validaciones;

/**
 * EJERCICIOS 1 y 3: añade las anotaciones de validación a los campos.
 *   username -> obligatorio, entre 3 y 20 caracteres
 *   email    -> obligatorio y con formato de email
 *   age      -> obligatoria y mayor o igual que 18
 *   password -> como mínimo 8 caracteres
 *   address  -> obligatoria y SE VALIDA TAMBIÉN su contenido (Ejercicio 3)
 */
public record RegistrationRequest(
        String username,
        String email,
        Integer age,
        String password,
        AddressRequest address
) {}
