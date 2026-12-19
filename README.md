# ManejoClientes: API REST de CRM con Spring Boot y JWT

Backend de un CRM pequeño para gestionar **clientes, tickets de atención y usuarios**, con autenticación JWT sin sesión, roles y pruebas automatizadas. Lo construí para practicar backend y calidad de software (pruebas unitarias, de repositorio y análisis con SonarQube).

Es solo el backend: no incluye interfaz. Se prueba con Postman o `curl`.

## Stack

| Área | Tecnología |
|---|---|
| Lenguaje y framework | Java 17 · Spring Boot 3.5 · Spring Web · Spring Data JPA (Hibernate) |
| Seguridad | Spring Security · JWT (jjwt, firmado con HMAC) · contraseñas con BCrypt · roles con `@PreAuthorize` |
| Base de datos | PostgreSQL (desarrollo y producción) · H2 en memoria para pruebas |
| Calidad | JUnit 5 y Mockito · JaCoCo · SonarQube |
| Otros | Bean Validation · Lombok · Actuator (`/actuator/health`) · Flyway como dependencia |

## Endpoints

Todos exigen un token válido, salvo `POST /auth/login` y los de `actuator`.

| Método | Ruta | Detalle |
|---|---|---|
| POST | `/auth/login` | Recibe `username` y `password`; devuelve `tokenType`, `accessToken` y `expiresIn` |
| GET · POST | `/clientes` | Listar · crear (**solo rol ADMIN**) |
| GET · PUT · DELETE | `/clientes/{id}` | Obtener · actualizar · eliminar (**eliminar solo ADMIN**) |
| GET · POST | `/tickets` | Listar · crear |
| GET · PUT · DELETE | `/tickets/{id}` | Obtener · actualizar · eliminar |
| GET · POST | `/usuarios` | Listar · crear |
| GET · PUT · DELETE | `/usuarios/{id}` | Obtener · actualizar · eliminar |

Modelo: un **cliente** tiene muchos **tickets**; cada ticket lo atiende un **usuario** (con rol) y tiene asunto, descripción, estado, prioridad y fechas de creación y cierre.

## Cómo ejecutarlo

Requisitos: JDK 17 y una base PostgreSQL llamada `crm`.

```bash
cd sistema-clientes-backend/clientes

# Windows (PowerShell): $env:DB_URL="..."; en Linux/macOS: export
export SPRING_PROFILES_ACTIVE=dev
export DB_URL=jdbc:postgresql://localhost:5432/crm
export DB_USERNAME=postgres
export DB_PASSWORD=<tu contraseña>
export JWT_SECRET_BASE64=$(openssl rand -base64 32)   # clave HMAC de al menos 256 bits

./mvnw spring-boot:run          # corre en el puerto 8081
```

Ningún secreto está en el repositorio: la conexión y la clave JWT se leen de variables de entorno.

### Pruebas y calidad

```bash
./mvnw test            # unitarias (Mockito) y de repositorio (@DataJpaTest con H2); JaCoCo genera el reporte de cobertura en target/site/jacoco
```

Los documentos de avance que acompañaron el desarrollo están en [`Documentos de avance/`](Documentos%20de%20avance); el de la versión 2 registra un 83,3 % de calidad de código en SonarQube, medido sobre las pruebas de la capa de servicios.

## Limitaciones conocidas

Es un proyecto de práctica, y esto es lo que le falta:

- **Roles parciales.** Solo crear y eliminar clientes exigen rol ADMIN. Cualquier usuario autenticado puede gestionar usuarios y tickets; falta restringir `/usuarios` por rol.
- **Sin migraciones.** Flyway está en las dependencias, pero el repositorio no incluye scripts de migración; en desarrollo Hibernate crea el esquema (`ddl-auto: update`) y en producción solo lo valida.
- **Sin pruebas de la capa web.** No hay pruebas con MockMvc, así que las reglas de autorización no están cubiertas por pruebas automáticas.
- **Sin interfaz ni despliegue automatizado** (no hay Dockerfile ni pipeline de CI).
- Las entidades se exponen directamente en la API, sin DTO.
