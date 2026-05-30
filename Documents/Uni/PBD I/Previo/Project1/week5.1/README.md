# CS2031 — Week 05 Lab 02: Transacciones en Spring Boot

Laboratorio práctico para comprender el manejo de transacciones en Spring Boot usando JPA/Hibernate, procesamiento asíncrono con eventos de aplicación y las problemáticas de concurrencia en sistemas de inventario.

---

## Contexto del dominio

Se modela un sistema simplificado de ventas con las siguientes entidades:

```
Client ──< Order ──< OrderDetail >── Product ──── Inventory
```

| Entidad        | Descripción                                          |
|----------------|------------------------------------------------------|
| `Client`       | Cliente con saldo (`money`)                          |
| `Order`        | Pedido de un cliente                                 |
| `OrderDetail`  | Línea de un pedido: producto, cantidad y precio unit |
| `Product`      | Producto con nombre, descripción y precio            |
| `Inventory`    | Stock disponible de un producto (relación 1:1)       |

---

## Flujo principal

1. Se crea un `OrderDetail` (POST `/orders/detail`).
2. `OrderDetailService.save()` persiste el detalle y publica un `InventoryUpdateEvent`.
3. `InventoryUpdateNotifier` escucha el evento con `@Async` y llama a `InventoryService.reduceStock()`.
4. `reduceStock()` lee el stock, ejecuta un proceso pesado (`heavyProcess`) y descuenta la cantidad.

Este flujo **sin transacciones correctamente definidas** es el punto de partida del laboratorio.

---

## Estructura del proyecto

```
src/main/java/org/week05lab01/
├── Week05Lab01Application.java          # @SpringBootApplication + @EnableAsync
├── client/
│   ├── application/ClientController.java
│   ├── domain/Client.java
│   ├── domain/ClientService.java
│   └── infrastructure/ClientRepository.java
├── order/
│   ├── application/OrderController.java
│   ├── domain/Order.java
│   ├── domain/OrderService.java
│   └── infrastructure/OrderRespository.java
├── orderDetail/
│   ├── application/OrderDetailController.java
│   ├── domain/OrderDetail.java
│   ├── domain/OrderDetailService.java
│   └── infrastructure/OrderDetailRepository.java
├── product/
│   ├── application/ProductController.java
│   ├── domain/Product.java
│   ├── domain/ProductService.java
│   └── infrastructure/ProductRepository.java
└── inventory/
    ├── application/InventoryController.java
    ├── domain/Inventory.java
    ├── domain/InventoryService.java
    ├── events/InventoryUpdateEvent.java
    ├── events/InventoryUpdateNotifier.java
    └── infrastructure/InventoryRepository.java
```

---

## Endpoints REST

| Método | URL                     | Descripción                             |
|--------|-------------------------|-----------------------------------------|
| GET    | `/client`               | Listar clientes                         |
| POST   | `/client`               | Crear cliente                           |
| GET    | `/orders`               | Listar órdenes                          |
| POST   | `/orders`               | Crear orden                             |
| GET    | `/orders/detail`        | Listar detalles de orden                |
| POST   | `/orders/detail`        | Crear detalle (dispara reducción stock) |
| GET    | `/products`             | Listar productos                        |
| POST   | `/products`             | Crear producto                          |
| GET    | `/inventory`            | Listar inventario                       |
| POST   | `/inventory`            | Crear ítem de inventario                |
| GET    | `/inventory/heavy?ms=N` | Simular proceso pesado de N ms          |

---

## Requisitos previos

- Java 21
- Maven 3.9+
- Docker y Docker Compose

---

## Configuración y arranque

### 1. Levantar la base de datos

```bash
docker compose up -d
```

Esto inicia un contenedor PostgreSQL 16 en el puerto `5432` con:

| Parámetro | Valor      |
|-----------|------------|
| Base de datos | `week05-db` |
| Usuario       | `postgres`  |
| Contraseña    | `postgres`  |

### 2. Variables de entorno

Crea un archivo `.env` en la raíz del proyecto (ver `.env.example`):

```env
DB_HOST=localhost
DB_PORT=5432
DB_NAME=week05-db
DB_USER=postgres
DB_PASSWORD=postgres
```

### 3. Ejecutar la aplicación

```bash
./mvnw spring-boot:run
```

La aplicación arranca en `http://localhost:8080`.

> **Nota:** `spring.jpa.hibernate.ddl-auto=create-drop` recrea el esquema en cada arranque.

---

## Conceptos del laboratorio

### Problema 1 — Condición de carrera en `reduceStock`

`InventoryService.reduceStock()` realiza una operación **read-modify-write** con un `Thread.sleep(60_000)` en medio para simular procesamiento pesado:

```java
public void reduceStock(Product product, Integer quantity) {
    Inventory inventory = repository.findByProductId(product.getId()); // lectura
    heavyProcess(60000L);                                               // 60 segundos
    inventory.setStock(inventory.getStock() - quantity);                // modificación
    repository.save(inventory);                                         // escritura
}
```

Sin `@Transactional`, dos solicitudes concurrentes pueden leer el mismo stock inicial y ambas descontarlo, resultando en stock incorrecto (lost update).

**Ejercicio:** Añadir `@Transactional` con el nivel de aislamiento adecuado (`SERIALIZABLE` o `REPEATABLE_READ`) y verificar el comportamiento con solicitudes concurrentes.

### Problema 2 — Transacción vs. evento asíncrono

`OrderDetailService.save()` publica un evento **dentro de la misma llamada** que guarda el detalle:

```java
public void save(OrderDetail orderDetail) {
    repository.save(orderDetail);                                          // persiste
    publisher.publishEvent(new InventoryUpdateEvent(this, ...));           // publica evento
}
```

`InventoryUpdateNotifier` procesa el evento en un hilo separado (`@Async`). Si el hilo principal hace rollback tras publicar el evento, el inventario ya se habrá modificado.

**Ejercicio:** Usar `@TransactionalEventListener(phase = AFTER_COMMIT)` para garantizar que el evento solo se procese si la transacción principal se confirmó.

### Problema 3 — Propagación de transacciones

Explorar cómo los diferentes modos de propagación (`REQUIRED`, `REQUIRES_NEW`, `NESTED`) afectan el comportamiento cuando un servicio llama a otro dentro de una transacción.

---

## Tecnologías

| Tecnología         | Versión |
|--------------------|---------|
| Spring Boot        | 3.2.5   |
| Spring Data JPA    | —       |
| Hibernate          | —       |
| PostgreSQL         | 16      |
| Lombok             | 1.18.40 |
| Java               | 21      |

---

## Objetivos de aprendizaje

- Entender qué es una transacción y por qué es necesaria.
- Usar `@Transactional` y sus atributos (`propagation`, `isolation`, `rollbackFor`).
- Identificar condiciones de carrera en operaciones concurrentes sobre la base de datos.
- Comprender la interacción entre transacciones y procesamiento asíncrono.
- Aplicar `@TransactionalEventListener` para garantizar consistencia en arquitecturas orientadas a eventos.
