# CS2031 DBP — Lab 2: Client Fundamentals (Backend)

Backend REST API construido con Spring Boot para el laboratorio de la semana 9 del curso **Desarrollo Basado en Plataformas (CS2031 - UTEC)**. Su propósito es servir como servidor que el cliente frontend consume usando Axios con programación asíncrona (`async/await`) y manejo de errores (`try/catch`).

## Contexto del laboratorio

El lab cubre los fundamentos de la capa cliente:

- Programación reactiva/asíncrona con `async/await`
- Manejo de errores con `try/catch`
- Consumo de APIs REST con Axios (`GET`, `POST`, `PUT`, `DELETE`)

Este backend expone los endpoints que el frontend debe consumir para practicar esos conceptos.

## Stack tecnológico

- **Java 21**
- **Spring Boot 3.3.4**
- **Spring Data JPA**
- **PostgreSQL** (producción)
- **H2** (disponible para pruebas locales)
- **Lombok**

## Endpoints disponibles

Base URL: `http://localhost:8080`

| Método | Ruta            | Descripción                  | Código de éxito |
|--------|-----------------|------------------------------|-----------------|
| GET    | `/student`      | Listar todos los estudiantes | 200             |
| GET    | `/student/{id}` | Obtener un estudiante por ID | 200             |
| POST   | `/student`      | Crear un estudiante          | 201             |
| PUT    | `/student/{id}` | Actualizar un estudiante     | 200             |
| DELETE | `/student/{id}` | Eliminar un estudiante       | 204             |

### Cuerpo de la petición (Student)

```json
{
  "firstname": "Juan",
  "lastname": "Pérez",
  "email": "juan.perez@utec.edu.pe",
  "phone": "999888777",
  "age": 20,
  "description": "Estudiante de Ciencias de la Computación",
  "password": "secreta123"
}
```

### Respuestas de error

| Código | Caso                              |
|--------|-----------------------------------|
| 404    | Estudiante no encontrado por ID   |

## Configuración

El proyecto requiere las siguientes variables de entorno para conectarse a PostgreSQL:

| Variable    | Descripción          |
|-------------|----------------------|
| `PG_HOST`   | Host de la base de datos |
| `PG_PORT`   | Puerto (por defecto `5432`) |
| `PG_DB`     | Nombre de la base de datos |
| `PG_USER`   | Usuario de PostgreSQL |
| `PG_PASSWORD` | Contraseña de PostgreSQL |

## Ejecutar el proyecto

```bash
# Con Maven Wrapper
./mvnw spring-boot:run

# Definiendo variables de entorno en línea
PG_HOST=localhost PG_PORT=5432 PG_DB=labdb PG_USER=postgres PG_PASSWORD=secret ./mvnw spring-boot:run
```

## CORS

El servidor acepta peticiones de cualquier origen (`*`) con los métodos `GET`, `POST`, `PUT`, `DELETE` y `OPTIONS`, lo que permite que el frontend local (React, HTML puro, etc.) consuma la API sin restricciones de CORS.

## Estructura del proyecto

```
src/main/java/lab/week7/backend/
├── config/
│   └── CorsConfig.java              # Configuración CORS global
├── user/
│   ├── application/
│   │   └── StudentController.java   # Endpoints REST
│   ├── domain/
│   │   ├── Student.java             # Entidad JPA
│   │   └── StudentService.java      # Lógica de negocio
│   ├── exception/
│   │   └── NotFoundException.java   # Excepción personalizada 404
│   └── infraestructure/
│       └── StudentRepository.java   # Repositorio JPA
└── GlobalHandleExceptions.java      # Manejo global de excepciones
```

## Colección Postman

Se incluye el archivo `Lab-week7.postman_collection.json` con todas las peticiones listas para probar la API.
