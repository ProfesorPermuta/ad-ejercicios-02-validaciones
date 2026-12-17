package com.repaso.validaciones;

/**
 * EJERCICIO 3: añade las anotaciones de validación.
 *   city    -> obligatoria (no vacía ni en blanco)
 *   zipCode -> exactamente 5 dígitos
 */
public record AddressRequest(
        String city,
        String zipCode
) {}
