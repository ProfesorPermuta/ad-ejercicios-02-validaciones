package com.repaso.validaciones;

/** Dirección tal y como la devuelve la API. YA ESTÁ HECHO. */
public record AddressResponse(String city, String zipCode) {

    public static AddressResponse from(AddressRequest request) {
        return request == null ? null : new AddressResponse(request.city(), request.zipCode());
    }
}
