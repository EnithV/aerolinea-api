# AerolineaAPI

API REST para gestión de vuelos, pasajeros y reservas de una aerolínea.

## Tecnologías

- Spring Boot 4.0.6
- Spring Data JPA / Hibernate
- PostgreSQL
- Bean Validation
- Swagger / OpenAPI (springdoc-openapi v2.5.0)

## Requisitos previos

- Java 17
- PostgreSQL (crear base de datos `aerolineaapi`)
- Maven (o usar el wrapper incluido)

## Configuración

1. Clonar el repositorio
2. Crear base de datos PostgreSQL llamada `aerolineaapi`
3. Configurar variable de entorno `DB_PASSWORD` con tu contraseña de PostgreSQL
4. Ejecutar con Maven: `./mvnw spring-boot:run`

## Endpoints principales

- `GET /vuelos` - Listar vuelos
- `POST /vuelos` - Crear vuelo
- `PUT /vuelos/{id}` - Actualizar vuelo
- `DELETE /vuelos/{id}` - Eliminar vuelo

- `GET /pasajeros` - Listar pasajeros
- `POST /pasajeros` - Crear pasajero
- `PUT /pasajeros/{id}` - Actualizar pasajero
- `DELETE /pasajeros/{id}` - Eliminar pasajero

- `GET /reservas` - Listar reservas
- `POST /reservas` - Crear reserva (con IDs de pasajero y vuelo)
- `PUT /reservas/{id}` - Actualizar reserva
- `DELETE /reservas/{id}` - Eliminar reserva

## Documentación Swagger

http://localhost:8080/swagger-ui.html

## Validaciones

- Campos obligatorios: origen, destino, fechaHora, estado (vuelo)
- Email con formato válido (pasajero)
- Fecha de reserva obligatoria

## Códigos de respuesta

- 200 OK - Éxito
- 201 Created - Recurso creado
- 204 No Content - Eliminación exitosa
- 400 Bad Request - Datos inválidos
- 404 Not Found - Recurso no encontrado

## Autor

Enith V.
