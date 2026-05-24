# ✈️ AerolineaAPI

API REST para la gestión de vuelos, pasajeros y reservas de una aerolínea, construida con Spring Boot 3, JPA/Hibernate y PostgreSQL.

---

## Tecnologías

- Java 21
- Spring Boot 3
- Spring Data JPA / Hibernate
- PostgreSQL
- Bean Validation (`jakarta.validation`)
- Springdoc OpenAPI 2.5.0 (Swagger UI)
- Maven

---

## Estructura del proyecto

```
src/main/java/com/cohorte11/aerolineaProyecto/
├── model/
│   ├── EstadoVuelo.java       # Enum: PROGRAMADO · EN_VUELO · ATERRIZADO · CANCELADO
│   ├── ClaseAsiento.java      # Enum: ECONOMICA · EJECUTIVA · PRIMERA_CLASE
│   ├── Vuelo.java
│   ├── Pasajero.java
│   └── Reserva.java
├── repository/
│   ├── VueloRepository.java
│   ├── PasajeroRepository.java
│   └── ReservaRepository.java
├── service/
│   ├── VueloService.java
│   ├── PasajeroService.java
│   └── ReservaService.java
├── controller/
│   ├── VueloController.java
│   ├── PasajeroController.java
│   └── ReservaController.java
└── dto/
    ├── ReservaRequestDTO.java
    └── ReservaResponseDTO.java
```

---

## Configuración

### 1. Crear la base de datos

```sql
CREATE DATABASE aerolineaapi;
```

### 2. Configurar `application.properties`

```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/aerolineaapi
spring.datasource.username=tu_usuario
spring.datasource.password=tu_contraseña
spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.dialect=org.hibernate.dialect.PostgreSQLDialect
```

### 3. Correr la aplicación

```bash
mvn spring-boot:run
```

Hibernate crea las tablas automáticamente al arrancar.

---

## Endpoints

### Vuelos — `/vuelos`

| Método | Ruta | Descripción | Código exitoso |
|--------|------|-------------|----------------|
| GET | `/vuelos` | Retorna la lista de todos los vuelos (`findAll`) | 200 |
| GET | `/vuelos/{id}` | Busca un vuelo por ID (`findById`). Si no existe retorna 404 | 200 / 404 |
| POST | `/vuelos` | Crea un vuelo nuevo (`save`) | 201 |
| PUT | `/vuelos/{id}` | Actualiza origen, destino, fechaHora y estado de un vuelo existente (`update`). Si no existe retorna 404 | 200 / 404 |
| DELETE | `/vuelos/{id}` | Elimina un vuelo por ID (`delete`) | 204 |

**Body para POST y PUT:**
```json
{
  "origen": "BOG",
  "destino": "MDE",
  "fechaHora": "2026-06-01T08:00:00",
  "estado": "PROGRAMADO"
}
```

---

### Pasajeros — `/pasajeros`

| Método | Ruta | Descripción | Código exitoso |
|--------|------|-------------|----------------|
| GET | `/pasajeros` | Retorna la lista de todos los pasajeros (`findAll`) | 200 |
| GET | `/pasajeros/{id}` | Busca un pasajero por ID (`findById`). Si no existe retorna 404 | 200 / 404 |
| POST | `/pasajeros` | Crea un pasajero nuevo (`save`) | 201 |
| PUT | `/pasajeros/{id}` | Actualiza nombre, apellido, documento y email de un pasajero existente (`update`). Si no existe retorna 404 | 200 / 404 |
| DELETE | `/pasajeros/{id}` | Elimina un pasajero por ID (`delete`) | 204 |

**Body para POST y PUT:**
```json
{
  "nombre": "Laura",
  "apellido": "Martínez",
  "documento": "10203040",
  "email": "laura@aerolinea.com"
}
```

---

### Reservas — `/reservas`

Las reservas usan DTOs para evitar ciclos de serialización. La entrada recibe IDs de pasajero y vuelo; la salida incluye los datos completos de ambos.

| Método | Ruta | Descripción | Código exitoso |
|--------|------|-------------|----------------|
| GET | `/reservas` | Retorna todas las reservas como `ReservaResponseDTO` (`findAll`) | 200 |
| GET | `/reservas/{id}` | Busca una reserva por ID (`findById`). Si no existe retorna 404 | 200 / 404 |
| POST | `/reservas` | Crea una reserva a partir de `pasajeroId` y `vueloId` (`save`) | 201 |
| PUT | `/reservas/{id}` | Actualiza fechaReserva, clase, pasajero y vuelo de una reserva existente (`update`). Si no existe retorna 404 | 200 / 404 |
| DELETE | `/reservas/{id}` | Elimina una reserva por ID (`delete`) | 204 |

**Body para POST y PUT (`ReservaRequestDTO`):**
```json
{
  "fechaReserva": "2026-06-01T09:00:00",
  "clase": "ECONOMICA",
  "pasajeroId": 1,
  "vueloId": 1
}
```

**Respuesta GET y POST (`ReservaResponseDTO`):**
```json
{
  "id": 1,
  "fechaReserva": "2026-06-01T09:00:00",
  "clase": "ECONOMICA",
  "pasajeroId": 1,
  "pasajeroNombre": "Laura Martínez",
  "vueloId": 1,
  "vueloOrigen": "BOG",
  "vueloDestino": "MDE"
}
```

---

## Validaciones

Las validaciones están declaradas con Bean Validation y se activan con `@Valid` en los métodos `POST` y `PUT` de cada controller. Datos inválidos retornan `400 Bad Request` antes de llegar a la base de datos.

| Entidad / DTO | Campo | Regla |
|---------------|-------|-------|
| `Vuelo` | `origen`, `destino` | `@NotBlank` — no puede estar vacío |
| `Vuelo` | `fechaHora`, `estado` | `@NotNull` — no puede ser nulo |
| `Pasajero` | `nombre`, `apellido`, `documento` | `@NotBlank` — no puede estar vacío |
| `Pasajero` | `email` | `@NotBlank` + `@Email` — formato válido requerido |
| `ReservaRequestDTO` | `fechaReserva`, `clase`, `pasajeroId`, `vueloId` | `@NotNull` — todos obligatorios |

---

## Documentación Swagger

Con la app corriendo, acceder a:

```
http://localhost:8080/swagger-ui.html
```

`VueloController` tiene anotaciones `@Tag` y `@Operation` para descripciones adicionales en la UI.

---

## Errores frecuentes

| Error | Causa probable | Solución |
|-------|----------------|----------|
| `NoSuchBeanDefinitionException` | Clase sin `@Service` o `@Repository` | Agregar la anotación correspondiente |
| `Connection refused` | Postgres no está corriendo o credenciales incorrectas | Verificar que Postgres esté activo y revisar `application.properties` |
| Las tablas no se crean | `ddl-auto` no está en `update` | Verificar `spring.jpa.hibernate.ddl-auto=update` |
| Columna enum guarda `0, 1, 2` | Falta `@Enumerated(EnumType.STRING)` | Agregar la anotación en el campo correspondiente |
| `StackOverflowError` al consultar reservas | Entidad expuesta con relaciones circulares | `ReservaService` convierte a `ReservaResponseDTO` vía `ReservaResponseDTO::desde` |
| Las validaciones no se disparan | Falta `@Valid` en el controller | Ya está agregado en todos los `@PostMapping` y `@PutMapping` |
| `500` al crear reserva | `pasajeroId` o `vueloId` no existe en la BD | Crear primero el pasajero y el vuelo |

---

## Autor

Desarrollado por **jvacevedov** — Generation Colombia · Cohorte 11 · Módulo Spring Boot.
Guía de:Ana Alvarado · Educadora Tech & Desarrolladora Full Stack · Todos los derechos reservados · linkedin.com/in/ana-alvarado-instructora-full-sta1c1k
