### 1. El Modelo (Entities) [[PBDI/Models]]

Es el corazón. Define cómo se guardan los datos en la base de datos.

- **Por qué primero**: Todo lo demás (tablas, consultas, lógica) depende de los atributos que definas aquí.

- **Acción**: Creas `User`, `Role` (Enum) y `Sale`.

### 2. Los Repositorios (Interfaces)

Es la capa que habla con la base de datos.

- **Qué haces**: Creas las interfaces que extienden de `JpaRepository`.

- **Importante**: Aquí defines los métodos de búsqueda personalizados, como `findByUsername`.

### 3. Data Transfer Objects (DTOs)

Son los objetos que viajan por el internet.

- **Regla de oro**: Nunca expongas tu entidad de base de datos directamente en el controlador.

- **Acción**: Creas `LoginRequest`, `RegisterRequest` y `SaleRequestDTO`.

### 4. Seguridad e Infraestructura (Security Config)

Este es el "filtro" de la aplicación.

- **Qué haces**: Configuras quién puede entrar a qué rutas y cómo se encriptan las contraseñas (BCrypt).

- **Hackathon Tip**: Es mejor configurar esto temprano para que toda la lógica de los servicios ya sepa cómo obtener al "usuario actual".

### 5. La Capa de Servicio (Business Logic)

Aquí vive la inteligencia de tu aplicación.

- **Acción**: El `AuthService` encripta la clave y guarda al usuario. El `SaleService` valida que haya stock o que la sucursal sea la correcta antes de guardar.

- **Manejo de Errores**: Aquí es donde lanzas excepciones personalizadas (ej: `UserNotFoundException`).

### 6. El Controlador (API Endpoints)

Es la cara pública de tu código.

- **Qué hace**: Recibe el JSON (DTO), le pide al servicio que haga el trabajo y devuelve una respuesta HTTP (200 OK, 201 Created, etc.).

- **Validación**: Usas `@Valid` para asegurarte de que el DTO sea correcto antes de procesarlo.

### 7. Manejo Global de Excepciones (The Shield)

- **Acción**: Creas una clase con `@RestControllerAdvice`.

- **Propósito**: Capturar cualquier error que ocurra en los pasos anteriores y devolverlo en el formato JSON que exige el requerimiento.