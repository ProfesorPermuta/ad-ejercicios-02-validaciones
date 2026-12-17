package com.repaso.validaciones;

import java.time.LocalDate;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

/** YA ESTÁ HECHO. Se usa en el Ejercicio 5. */
public record EventRequest(
        @NotBlank(message = "El nombre es obligatorio") String name,
        @NotNull(message = "La fecha de inicio es obligatoria") LocalDate startDate,
        @NotNull(message = "La fecha de fin es obligatoria") LocalDate endDate
) {}
