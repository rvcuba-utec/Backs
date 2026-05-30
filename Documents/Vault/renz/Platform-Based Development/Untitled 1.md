# Guía Definitiva: Desarrollo Basado en Plataformas (Spring Boot)
## Arquitectura, HTTP, Manejo de Errores y Patrón DTO

Esta guía cubre los fundamentos esenciales para construir APIs RESTful robustas, escalables y profesionales usando Java y Spring Boot. Pasaremos de los conceptos arquitectónicos básicos hasta el manejo avanzado de excepciones y transferencia segura de datos.

---

## 1. Arquitectura de Software: De Monolitos a N-Capas

Para entender cómo manejar datos y errores, primero debemos entender dónde ocurren. La evolución de la arquitectura web se divide en:

*   **1 Layer (Monolítica):** Aplicación y almacenamiento en el mismo entorno físico/lógico. Difícil de escalar.
*   **2 Layers (Cliente-Servidor):** Separación básica. Un navegador (Frontend) se comunica con un servidor web.
*   **3 Layers:** Separación de responsabilidades. Cliente (Móvil/Web) -> Servidor de Aplicaciones -> Base de Datos.
*   **N Layers:** Arquitecturas modernas para alta disponibilidad. Incluye balanceadores de carga, servidores DNS, múltiples instancias de backend (microservicios o monolitos replicados) y clusters de bases de datos.

### La Arquitectura por Capas en Spring Boot
Spring Boot utiliza una arquitectura estructurada en capas ("Separation of Concerns"). Ninguna capa debe saltarse a la otra; la comunicación es secuencial:

1.  **Controller (Capa de Presentación/API):** Recibe las peticiones HTTP (Request), delega la lógica y devuelve una respuesta HTTP (Response). Un controlador puede tener mas de un servicio (controlador de pedidos puede llamar al servicio de clientes y el de productos).
2.  **Service (Capa de Lógica de Negocio):** El "cerebro" de la aplicación. Aquí residen las reglas de negocio, cálculos y validaciones complejas.
3.  **Repository (Capa de Acceso a Datos):** Interfaces (usualmente Spring Data JPA) que se comunican directamente con la base de datos.
4.  **Entity / Domain:** Clases de Java que representan las tablas de la base de datos (mapeo ORM).

---

## 2. Códigos de Estado HTTP: El Idioma de la Web

Cuando el *Frontend* se comunica con el *Backend*, el servidor debe responder no solo con datos, sino con un **código de estado** que resuma el resultado de la operación. 

### Categorías Universales:
*   **1xx (Informativos):** Petición recibida, continuando proceso.
*   **2xx (Éxito):** El servidor entendió, procesó y resolvió la petición correctamente.
*   **3xx (Redirecciones):** El recurso ha cambiado de lugar o se requiere una acción extra (ej. Autenticación OAuth2).
*   **4xx (Errores del Cliente):** El frontend envió algo mal (datos inválidos, falta de permisos, rutas inexistentes).
*   **5xx (Errores del Servidor):** El backend falló catastróficamente por un error de código, caída de BD o infraestructura.

### Diccionario Esencial de Códigos HTTP (Mejores Prácticas)

| Código  | Mensaje                 | Cuándo usarlo en una API REST                                                                 |
| :------ | :---------------------- | :-------------------------------------------------------------------------------------------- |
| **100** | `Continue`              | Servidor recibe los encabezados pero se debe enviar el body                                   |
| **101** | ``Switching Protocols`` | El cliente pidio canbiar el protocolo                                                         |
| **102** | `Processing`            | El servidor recibió la petición completa pero el procesamiento tardará mucho.                 |
| **200** | `OK`                    | Respuesta por defecto para `GET`, `PUT`, o `PATCH` exitosos.                                  |
| **201** | `Created`               | Éxito al crear un nuevo recurso mediante un `POST`.                                           |
| **202** | `Accepted`              | La petición ha sido recibida pero aún no se ha procesado.                                     |
| **204** | `No Content`            | Petición exitosa, pero no hay cuerpo de respuesta (ej. después de un `DELETE`).               |
| **301** | `Moved Permanently`     | El recurso ahora vive en una URL diferente de forma permanente.                               |
| **302** | `Found`                 | El recurso está temporalmente en otra URL. Útil para mantenimientos cortos o tests A/B.       |
| **304** | `Not Modified`          | El recurso no ha cambiado desde la última vez.                                                |
| **400** | `Bad Request`           | Errores de sintaxis en el JSON o validaciones de formato que fallan.                          |
| **401** | `Unauthorized`          | El usuario no ha iniciado sesión (falta token o es inválido).                                 |
| **403** | `Forbidden`             | El usuario está logueado, pero **no tiene permisos** para ver este recurso.                   |
| **404** | `Not Found`             | El recurso solicitado (`GET /users/99`) no existe en la base de datos o la URL es incorrecta. |
| **405** | `Method Not Allowed`    | Se intenta usar un método no soportado (ej. un `POST` en una ruta que solo acepta `GET`).     |
| **409** | `Conflict`              | Colisión de datos (ej. intentar registrar un email que ya existe).                            |
| **422** | `Unprocessable Entity`  | El JSON es válido, pero viola lógicas de negocio (ej. "La edad debe ser mayor a 18").         |
| **429** | `Too Many Requests`     | El usuario ha enviado demasiadas peticiones en un periodo corto.                              |
| **500** | `Internal Server Error` | Excepción no controlada en el código Java. (¡Evitar que el usuario vea esto!).                |

---

## 3. Manejo de Excepciones en Java

Para evitar devolver un `500 Internal Server Error` cada vez que algo falla, debemos entender cómo Java maneja los errores.

### La Jerarquía de Excepciones
Todo hereda de la clase `Throwable`:
1.  **Error:** Errores del sistema (ej. `OutOfMemoryError`). Son irrecuperables. **NO se manejan**.
2.  **Exception:**
    *   **Checked Exceptions:** El compilador te *obliga* a manejarlas (con `try-catch` o `throws`). Ejemplo: `IOException`, `SQLException`.
    *   **Unchecked (Runtime Exceptions):** Ocurren en tiempo de ejecución debido a errores de lógica (ej. `NullPointerException`, `IllegalArgumentException`).

### Propagación de Errores (Error Propagation)
Si un error ocurre en el `Repository`, sube al `Service`. Si el `Service` no lo atrapa, sube al `Controller`. Si el `Controller` no lo atrapa, llega al usuario rompiendo la aplicación y revelando información sensible (Stacktrace).

**Regla de oro:** Nunca dejes que el usuario vea un error del sistema. Los atacantes usan los *stacktraces* para descubrir qué base de datos usas y buscar vulnerabilidades.

---

## 4. Problem Details (RFC 7807)

**El problema:** Devolver un código `400` o `404` no es suficiente. El Frontend necesita saber *qué* falló exactamente para mostrar un mensaje útil al usuario.

**La solución:** El estándar de la industria llamado **Problem Details**. Estandariza la estructura del JSON de error bajo el *media-type* `application/problem+json`.

**Estructura del Problem Detail:**
*   `type`: URI que documenta el tipo de error.
*   `title`: Título corto y genérico del error (ej. "Saldo insuficiente").
*   `detail`: Explicación humana detallada (ej. "Tu saldo es $30, pero el producto cuesta $50").
*   `instance`: La URI donde ocurrió el error (ej. `/api/compras/123`).
*   *Campos extendidos*: Puedes agregar atributos extra como `balance_actual`, `errores_de_validacion`, etc.

*💡 Tip Pro: En Spring Boot 3+, puedes activar este soporte globalmente agregando `spring.mvc.problem-details.enabled=true` en tu archivo `application.properties`.*

---

## 5. Error Handling en Spring Boot: La Forma Profesional

### ❌ La mala práctica (Múltiples bloques try-catch)
Hacer esto ensucia los controladores y rompe la legibilidad:

```java
// ANTIPATRÓN: No hagas esto
@GetMapping("/divide/{a}/{b}")
public ResponseEntity<?> divide(@PathVariable Long a, @PathVariable Long b) {
    try {
        return ResponseEntity.ok(service.divide(a, b));
    } catch (IllegalArgumentException e) {
        return ResponseEntity.badRequest().body("Error");
    } catch (ArithmeticException e) {
        return ResponseEntity.status(422).body("División por cero");
    }
}
```

### ✅ La mejor práctica (`@RestControllerAdvice`)
Spring proporciona `@RestControllerAdvice` (junto con `@ExceptionHandler`) para interceptar todas las excepciones lanzadas en cualquier parte de la aplicación y formatearlas centralizadamente.

**Ejemplo de un Manejador de Errores Global Robusto:**

```java
import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.net.URI;

@RestControllerAdvice // Centraliza errores de todos los Controllers
public class GlobalExceptionHandler {

    @ExceptionHandler(ArithmeticException.class)
    public ProblemDetail handleArithmeticException(ArithmeticException ex) {
        ProblemDetail problemDetail = ProblemDetail.forStatusAndDetail(
                HttpStatus.UNPROCESSABLE_ENTITY, ex.getMessage());
        
        problemDetail.setTitle("Error Matemático");
        problemDetail.setType(URI.create("https://api.tuapp.com/errors/math-error"));
        problemDetail.setProperty("timestamp", System.currentTimeMillis()); // Campo custom
        
        return problemDetail;
    }

    // Manejo de recursos no encontrados de manera genérica
    @ExceptionHandler(ResourceNotFoundException.class) // Excepción custom tuya
    public ProblemDetail handleNotFound(ResourceNotFoundException ex) {
        return ProblemDetail.forStatusAndDetail(HttpStatus.NOT_FOUND, ex.getMessage());
    }
}
```
*Con esto, tus Controllers quedan limpios, delegando al Service la ejecución y al Advice el manejo de fallos.*

---

## 6. Data Transfer Object (DTO)

### ¿Qué es un DTO y por qué es obligatorio en entornos profesionales?
Un **DTO (Objeto de Transferencia de Datos)** es un POJO (Plain Old Java Object) que encapsula datos para enviarlos entre el Cliente y el Servidor.

**¿Por qué NUNCA debemos exponer la Entidad (`@Entity`) directamente al cliente?**
1.  **Seguridad (Vulnerabilidad Mass Assignment):** Si devuelves o aceptas el `User` Entity directo, un atacante podría enviar en el JSON `"rol": "ADMIN"` o `"saldo": 999999` y la BD lo guardaría.
2.  **Acoplamiento:** Cambiar el nombre de una columna en la base de datos rompería el contrato de la API y el Frontend fallaría.
3.  **Exceso de Información:** Expones contraseñas (hash), fechas de auditoría y relaciones de BD que el cliente no necesita ni debe ver.

### El Flujo Correcto con DTOs

1. Cliente envía `RequestDTO`.
2. Controller recibe `RequestDTO` y lo valida.
3. Controller pasa `RequestDTO` al Service.
4. Service mapea el `RequestDTO` a una `Entity`.
5. Service guarda la `Entity` usando el Repository.
6. Service mapea la `Entity` resultante a un `ResponseDTO` y lo retorna al Controller.

### Ejemplo de Implementación (con Validaciones)

**La Entidad (Privada, mapeada a BD):**
```java
@Entity
public class User {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String email;
    private String password;
    private String role; // El usuario normal no debe poder modificar esto
}
```

**El Request DTO (Lo que el usuario ingresa para registrarse):**
```java
public record UserRequestDto( // Usar 'record' de Java 14+ es ideal para DTOs
    @NotBlank(message = "El nombre es obligatorio")
    String name,
    
    @Email(message = "Email inválido")
    String email,
    
    @Size(min = 8, message = "La contraseña debe tener 8 caracteres")
    String password
) {}
```

**El Response DTO (Lo que devolvemos al frontend):**
```java
public record UserResponseDto(
    Long id,
    String name,
    String email
    // ¡Nota que NUNCA devolvemos la contraseña aquí!
) {}
```

**El Controller (Usando `@Valid`):**
```java
@RestController
@RequestMapping("/api/users")
public class UserController {

    private final UserService service;

    public UserController(UserService service) {
        this.service = service;
    }

    @PostMapping
    // @Valid ejecuta las validaciones del DTO automáticamente
    public ResponseEntity<UserResponseDto> createUser(@RequestBody @Valid UserRequestDto dto) {
        UserResponseDto response = service.createUser(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(response); // 201 Created
    }
}
```

---

## 🏆 Resumen de Éxito para tu Quiz:
*   Conoce tus **capas**: Controller (API), Service (Negocio), Repository (Datos).
*   Conoce tus **HTTP Status**: 200 (OK), 201 (Creado), 400 (Mal Request), 401/403 (Autenticación/Permisos), 404 (No existe), 500 (Error de código).
*   **No atrapes errores en el controller**: Usa `@RestControllerAdvice` y devuelve el estándar **Problem Details**.
*   **NUNCA expongas Entities**: Usa **DTOs** (Data Transfer Objects) para filtrar la entrada (seguridad) y formatear la salida.