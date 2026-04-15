# Contratación - módulo de Postulación

Proyecto Spring Boot organizado con el mismo enfoque del proyecto Scooter:

- `domain`
- `application/inputport`
- `application/outputports`
- `application`
- `infrastructure/in/controllers`
- `infrastructure/out/entities`
- `infrastructure/out/repository`
- `infrastructure/out/mapper`
- `infrastructure/out/adapter`

## Requisitos

- Java 17
- Maven 3.9+
- MySQL 8+

## Base de datos

Crea la base de datos con:

```sql
CREATE DATABASE contratacion;
```

Luego ajusta `src/main/resources/application.properties` con tu usuario y contraseña.

## Ejecutar

```bash
mvn clean spring-boot:run
```

## Probar endpoints

### Crear postulación

```http
POST /api/postulaciones
Content-Type: application/json
```

```json
{
  "candidatoId": 1,
  "vacanteId": 2,
  "fechaPostulacion": "2026-04-14",
  "estado": "PENDIENTE"
}
```

### Obtener todas

```http
GET /api/postulaciones
```

### Obtener por id

```http
GET /api/postulaciones/1
```

### Actualizar

```http
PUT /api/postulaciones/1
Content-Type: application/json
```

```json
{
  "candidatoId": 1,
  "vacanteId": 5,
  "fechaPostulacion": "2026-04-14",
  "estado": "EN_REVISION"
}
```

### Eliminar

```http
DELETE /api/postulaciones/1
```

## Notas

- Los tests usan H2 para que el proyecto pueda probarse sin MySQL.
- En ejecución normal, la aplicación está configurada para MySQL.
- Si quieres integrarlo en tu proyecto actual, puedes copiar la estructura y renombrar el paquete raíz.
