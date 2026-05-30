# 📘 Guía Definitiva: Desarrollo Basado en Plataformas (CS 2031)
**Diseño de Sistemas Robustos, Escalables y Arquitectura N-Capas**

## 🎯 1. Objetivos y Logros del Curso
El desarrollo de software moderno requiere ir más allá de simplemente escribir código que funcione. Requiere diseñar sistemas que puedan crecer, mantenerse y evolucionar con el tiempo. Los pilares de esta unidad son:
1. **Comprender el principio de Interfaz Uniforme** y su impacto directo en la escalabilidad y facilidad de mantenimiento del software (Diseño RESTful).
2. **Analizar y evaluar arquitecturas de software**, específicamente la evolución hacia sistemas de N-Capas.
3. **Integración práctica:** Aplicar estos conceptos teóricos utilizando el framework **Spring Boot** para diseñar sistemas backend robustos.

---

## 🖥️ 2. Arquitectura Cliente-Servidor: El Estándar Web
El modelo Cliente-Servidor es la base de la web moderna. Consiste en dividir el sistema en proveedores de recursos (servidores) y demandantes de recursos (clientes, como navegadores web, apps móviles o wearables).

### ✅ Ventajas (Por qué lo usamos)
* **Modularidad y Separación de Intereses (Separation of Concerns):** El cliente se enfoca exclusivamente en la Interfaz de Usuario (UI) y la Experiencia de Usuario (UX), mientras que el servidor gestiona la lógica de negocio y el almacenamiento. 
* **Comunicación Asíncrona:** Basado en el modelo *Request - Wait - Answer*. Un servidor puede procesar múltiples peticiones de diferentes clientes sin bloquearse.
* **Implantación Flexible e Independiente:** Puedes actualizar el frontend (ej. la App Móvil) sin tener que apagar o modificar el backend, y viceversa. Permite ecosistemas heterogéneos (un servidor hecho en Java comunicándose con clientes en React, iOS y Android simultáneamente).
* **Alta Escalabilidad:** Permite atender a un gran número de clientes de forma concurrente optimizando los tiempos de procesamiento mediante técnicas como balanceo de carga.

### ❌ Desventajas y Retos (A qué debemos prestar atención)
* **Mayor Complejidad Arquitectónica:** Gestionar componentes distribuidos requiere lidiar con la serialización de datos (JSON/XML), control de versiones de APIs y despliegues coordinados.
* **Congestión y Dependencia de la Red:** La latencia es el gran enemigo. Si la red falla, la aplicación entera puede quedar inutilizable.
* **Superficie de Ataque Vulnerable (Menos Robusto por defecto):** Exige implementar capas de seguridad estrictas:
  * *Autenticación y Autorización:* (Tokens JWT, OAuth2).
  * *Protección de datos:* Riesgo de interceptación (MitM - Man in the Middle), lo que obliga a usar encriptación (HTTPS/TLS).
  * *Ataques maliciosos:* Riesgo de inyección de código (SQL Injection, XSS) si no se validan los inputs del cliente.

---

## 🔗 3. Interfaz Uniforme y Diseño de APIs (URIs y Endpoints)
Para que sistemas distribuidos se comuniquen eficientemente, necesitamos un "enchufe estándar" (como los enchufes eléctricos universales). En la ingeniería de software, esto se llama **Interfaz Uniforme**.

**¿Qué es?** Es una forma coherente, generalizada y predecible de consultar datos y ejecutar acciones en un sistema distribuido, independientemente de qué trate la aplicación.

### Anatomía de un URI (Identificador Uniforme de Recursos)
Para interactuar con recursos, debemos saber localizarlos. Un URI estándar se compone de:
`[Protocolo]://[Subdominio].[Dominio]/[Ruta]?[QueryString]#[Etiqueta]`
* *Ejemplo:* `https://www.ejemplo.com/pagina/subpagina?parametro1=ABCD#etiqueta`

### 🚫 Malas Prácticas vs. ✅ Buenas Prácticas (Diseño RESTful)
El error más común de los desarrolladores novatos es poner **verbos de acción dentro de la URL**. En una arquitectura profesional, **la URL debe representar un sustantivo (el recurso)**, y la acción debe ser dictada por el **Método HTTP (GET, POST, PUT, DELETE)**.

| Acción a realizar | 🚫 Mala Práctica (Anti-patrón) | ✅ Buena Práctica (Estándar REST) | Explicación |
| :--- | :--- | :--- | :--- |
| **Actualizar un pedido** | `PUT /orders/update/{order_id}` | `PUT /orders/{order_id}` | La palabra "update" sobra, ya que el método `PUT` indica por sí solo la intención de actualizar. |
| **Eliminar un cliente** | `GET api/deleteCenter?id=1` | `DELETE /customers/{id}` | NUNCA uses `GET` para alterar/eliminar datos. Usa el verbo `DELETE` y especifica el recurso en la ruta. |
| **Agregar un producto** | `PUT /products/addProduct` | `POST /products` | Para crear nuevos recursos se usa `POST`. Al enviar los datos a `/products`, se entiende que se está agregando uno nuevo a la colección. |
| **Obtener usuarios** | `GET /car/owner` | `GET /users?page=1` | Nombres claros. Si quieres una lista de usuarios, usa `/users`. Además, es excelente práctica usar *QueryStrings* (`?page=1`) para paginar resultados y no saturar el servidor. |

---

## 🏗️ 4. Sistemas Resilientes y Escalables: Arquitectura N-Capas
A medida que el software crece, no podemos tener todo el código mezclado. La evolución de la arquitectura de software se divide en:

1. **1 Layer (Monolítico básico):** Aplicación y almacenamiento de archivos en el mismo bloque. Imposible de escalar, si algo falla, todo colapsa.
2. **2 Layers (Cliente-Servidor tradicional):** El navegador web se comunica con un servidor web simple.
3. **3 Layers:** Se introduce una separación real: Cliente (App/Web) ➔ Servidor Web (Lógica) ➔ Base de Datos SQL (Almacenamiento).
4. **N-Layers (Arquitectura Empresarial Moderna):** 
   * *Cliente* ➔ *DNS* (Resuelve el nombre de dominio) ➔ *Load Balancer* (Balanceador de carga que distribuye el tráfico equitativamente para evitar caídas) ➔ *Múltiples Application Servers* (Nodos redundantes) ➔ *Base de Datos*.

### Beneficios de las N-Capas
* **Desacoplamiento Absoluto:** Puedes cambiar la tecnología de la base de datos sin afectar el frontend, o rediseñar la app móvil sin tocar la base de datos.
* **Integridad de Datos Superior:** Los datos se validan en el frontend, luego se re-validan en la capa de negocio, y nuevamente en la base de datos. Esto minimiza drásticamente la corrupción de información.
* **Seguridad Reforzada:** El cliente NUNCA interactúa directamente con la base de datos. Cualquier ataque tiene que atravesar múltiples firewalls y capas de validación lógica antes de llegar a los datos sensibles.

---

## 🍃 5. Arquitectura de Flujo en Spring Boot y JPA
Spring Boot es el framework líder en la industria para construir aplicaciones Java empresariales basadas en N-Capas.

### El Flujo de Peticiones (Flow Architecture)
Cuando un cliente hace una petición HTTP a nuestro servidor Spring Boot, atraviesa una serie de capas altamente estructuradas:

1. **Client (Frontend):** Envía peticiones (requests) vía HTTPS (JSON).
2. **Controller (Controlador):** Es el "recepcionista". Expone los endpoints REST (ej. `@GetMapping`), recibe la petición, la valida superficialmente y se la pasa a la capa de servicio.
3. **Service Layer (Capa de Negocio):** Aquí reside el "cerebro" de la app. Contiene los algoritmos, reglas de negocio y cálculos. Si necesita datos, llama al Repositorio.
4. **Repository (Capa de Acceso a Datos):** Interfaces (ej. `JpaRepository`) que extienden servicios CRUD (Crear, Leer, Actualizar, Borrar). Se comunican con la base de datos.
5. **Model (Entidades):** Clases Java que representan tablas en la Base de Datos (ej. la clase `Usuario` representa la tabla `usuarios`).
6. **Database:** El motor de base de datos relacional final (PostgreSQL, MySQL, etc.).

### Entendiendo la Pila JPA (Java Persistence API)
Spring Boot no habla con SQL directamente, utiliza múltiples capas de abstracción para facilitarnos la vida:
* **Application:** Tu código.
* **Spring Data JPA:** Te permite hacer consultas a la BD casi sin escribir SQL (ej. `findByEmail()`).
* **JPA & Hibernate:** Hibernate es el ORM (Mapeador Objeto-Relacional) que traduce tus objetos de Java a consultas SQL reales de forma automática.
* **JDBC:** El driver de bajo nivel que ejecuta físicamente el comando en la base de datos.
* **Relational Database:** Donde viven los datos.

---

## 📢 6. Anuncios y Evaluaciones del Curso (CS 2031)
Para poner en práctica todos los conceptos aprendidos, el curso se evaluará a través de proyectos reales de la industria:

* 💻 **Hackathon 0:** Evento introductorio. *¡No olvides escanear el QR proporcionado por tus profesores para sugerir temas para la asesoría de esta semana!*
* 🔬 **Laboratorio E2E (End-to-End):** Evaluación Continua 2. Representa el **20%** de tu calificación final. Demostrarás el dominio desde el diseño de la API hasta la conexión con la base de datos.
* 🚗 **Proyecto Principal de DBP (40% de la nota): Clon de Uber.** 
  * **Objetivo:** Construirás un sistema altamente complejo integrando todas las herramientas (Arquitectura Cliente-Servidor, APIs REST, Spring Boot, JPA).
  * **Primer Entregable:** Presentación y Pivoteo de propuestas de tu proyecto.
  * **Deadline:** Tienes como plazo máximo la **Semana 3** para esta presentación.

---
*Documento preparado como material de refuerzo intensivo para estudiantes de Ingeniería y Tecnología.*