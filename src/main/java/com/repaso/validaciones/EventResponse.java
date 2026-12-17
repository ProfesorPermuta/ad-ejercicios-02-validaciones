package com.repaso.validaciones;

import java.time.LocalDate;

/** Evento tal y como lo devuelve la API. YA ESTÁ HECHO. Se usa en el Ejercicio 5. */
public record EventResponse(String name, LocalDate startDate, LocalDate endDate) {

    public static EventResponse from(EventRequest request) {
        return new EventResponse(request.name(), request.startDate(), request.endDate());
    }
}
