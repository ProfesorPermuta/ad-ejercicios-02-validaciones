# Boletín 2: Validaciones

Repaso teórico: `02-validaciones.md` (apuntes del curso)

## Cómo trabajar

1. Abre esta carpeta como proyecto Maven (Java 25). La dependencia `spring-boot-starter-validation` ya está en el `pom.xml`.
2. Edita los ficheros indicados en cada ejercicio (busca los comentarios `TODO` y `EJERCICIO`).
3. Comprueba tu trabajo:
   ```
   mvn test                          # todos los ejercicios
   mvn test -Dtest=Ejercicio2Test    # solo el ejercicio 2
   ```
4. Un ejercicio está **completo cuando todos los tests de su clase pasan**.

No modifiques `EventRequest`, las clases `...Response` ni nada de `src/test`.

**Lo que entra y lo que sale de la API son DTOs distintos**: `<Entidad>Request` para lo que envía el cliente y `<Entidad>Response` para lo que se le devuelve. Las validaciones van en los `Request`; los `Response` ya están hechos.

> Los ejercicios 2 y 3 dependen del 1: hazlos en orden.

---

## Ejercicio 1: validar el `@RequestBody` con `@Valid`

`POST /api/register` recibe un `RegistrationRequest` y devuelve un `RegistrationResponse` (sin la contraseña). Añade las anotaciones a [RegistrationRequest.java](src/main/java/com/repaso/validaciones/RegistrationRequest.java) y activa la validación en [RegistrationController.java](src/main/java/com/repaso/validaciones/RegistrationController.java).

| Campo | Regla |
|---|---|
| `username` | Obligatorio (no `null`, ni vacío, ni solo espacios). Entre 3 y 20 caracteres |
| `email` | Obligatorio y con formato de email |
| `age` | Obligatoria y mayor o igual que 18 |
| `password` | Mínimo 8 caracteres |

Una petición válida devuelve `201`; una inválida, `400`.

Pistas: `@NotBlank`, `@Size`, `@Email`, `@NotNull`, `@Min`, `@Valid`. Recuerda que `age` es `Integer` (no `int`) para poder detectar que falta.

---

## Ejercicio 2: respuesta de error con un mensaje por campo

Por defecto Spring devuelve un `400` vacío. Escribe en [ValidationHandler.java](src/main/java/com/repaso/validaciones/ValidationHandler.java) un `@ExceptionHandler` para `MethodArgumentNotValidException` que responda `400` con un `ErrorResponse` (ya está creado), con los mensajes por campo en `errors`:

```json
{
  "status": 400,
  "error": "Bad Request",
  "message": "Error de validación",
  "path": "/api/register",
  "timestamp": "2026-12-15T10:30:00",
  "errors": {
    "username": "El username debe tener entre 3 y 20 caracteres",
    "age": "Debe ser mayor de edad"
  }
}
```

- Solo aparecen los campos que fallan.
- Los mensajes los pones tú con el atributo `message = "..."` de cada anotación del Ejercicio 1, no pueden ser los textos por defecto.

Pistas: `ex.getBindingResult().getFieldErrors()`, `getField()`, `getDefaultMessage()`.

---

## Ejercicio 3: validar objetos anidados

`RegistrationRequest` contiene un `AddressRequest`. Haz que se valide también su contenido:

- `address` es obligatoria.
- `address.city`: obligatoria.
- `address.zipCode`: exactamente 5 dígitos.

Un fallo en la dirección da `400`, y con el handler del Ejercicio 2 la clave dentro de `errors` es `address.zipCode`.

Pistas: `@Valid` sobre el campo `address`, `@Pattern(regexp = "\\d{5}")`.

---

## Ejercicio 4: validar `@PathVariable` y `@RequestParam`

En [UserController.java](src/main/java/com/repaso/validaciones/UserController.java):

| Petición | Regla |
|---|---|
| `GET /api/users/{id}` | `id` debe ser positivo (mayor que 0) |
| `GET /api/users?page=N` | `page` no puede ser negativo |

Si no se cumple, la respuesta es `400` con un `ErrorResponse` cuyo `errors` explique el fallo (campo → mensaje).

Pistas:
- Restricciones `@Positive` y `@Min` directamente sobre el parámetro.
- La clase necesita `@Validated`. Entonces la excepción es `ConstraintViolationException`: añade su `@ExceptionHandler` en `ValidationHandler`. `getConstraintViolations()` da cada fallo con `getPropertyPath()` y `getMessage()`.
- (Spring 6.1+ también puede validar sin `@Validated` y lanza `HandlerMethodValidationException`. Cualquiera de las dos vías es válida mientras la respuesta sea `400` con el `ErrorResponse`.)

---

## Ejercicio 5: validación manual con `if` en el controller

Escribe en [EventController.java](src/main/java/com/repaso/validaciones/EventController.java) el endpoint `POST /api/events` que recibe un `EventRequest` (`name`, `startDate`, `endDate`; ya trae sus anotaciones).

1. Valida el `EventRequest` con `@Valid`.
2. Con un `if`, comprueba que `endDate` **no sea anterior** a `startDate`. Si lo es, responde `400` con un `ErrorResponse` que lleve `"errors": {"endDate": "<mensaje>"}`.
3. Si todo es correcto, responde `201` con un `EventResponse` (tienes `EventResponse.from(request)`). Un evento de un solo día (inicio = fin) es válido.

Pistas: `LocalDate.isBefore(...)`, para el error, lanza una excepción propia que lleve el `Map.of(...)` y devuelve un `ErrorResponse` con él desde un `@ExceptionHandler` con `@ResponseStatus(HttpStatus.BAD_REQUEST)`. Para el `201`, `@ResponseStatus(HttpStatus.CREATED)`.
