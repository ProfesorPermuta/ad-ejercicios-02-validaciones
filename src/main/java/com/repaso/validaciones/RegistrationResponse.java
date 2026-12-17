package com.repaso.validaciones;

/** Lo que devuelve la API tras un registro: sin password. YA ESTÁ HECHO. */
public record RegistrationResponse(String username, String email, Integer age, AddressResponse address) {

    public static RegistrationResponse from(RegistrationRequest request) {
        return new RegistrationResponse(request.username(), request.email(), request.age(),
                AddressResponse.from(request.address()));
    }
}
