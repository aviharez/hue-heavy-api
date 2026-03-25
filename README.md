# Hue & Heavy - Pigment Formula Management API

A Spring Boot REST API for cataloguing and managing custom pigment paint formulas for the Hue & Heavy boutique art supply shop.

---

## Tech Stack 
| Layer | Technology |
|-------|------------|
| Language | Java 17 |
| Framework | Spring Boot 4.0.4 |
| Persistence | Spring Data JPA + H2 (in-memory) |
| Validation | Jakarta Bean Validation |
| API Docs | SpringDoc OpenAPI 2 (Swagger UI) |
| Build | Maven |

---

## Prerequisites

- Java 17+
- Maven 3.9+

---

## Running the Application

```bash
# Clone / open the project, then from the project root:
./mvnw spring-boot:run 
```

The server starts on **http://localhost:8080**.

> **Windows users:** use `mvnw.cmd spring-boot:run` instead of `./mvnw`.

---

## Developer Tools (available while running)

| Tool | URL |
|------|-----|
| Swagger UI | http://localhost:8080/swagger-ui.html |
| OpenAPI JSON | http://localhost:8080/api-docs |
| H2 Console | http://localhost:8080/h2-console |

**H2 Console credentials:**
- JDBC URL: `jdbc:h2:mem:hueheavydb`
- Username: `sa`
- Password: *(leave blank)*

---

## API Reference

### Base URL

```
http://localhost:8080/api/formulas
```

---

### Endpoint

#### `GET /api/formulas`
List all formulas. Optionally filter by artist.

**Query Parameters**

| Parameter | Type | Required | Description |
|-----------|------|----------|-------------|
| `artist` | string | No | Filter by artist name (case-insensitive) |

**Examples**
```
GET /api/formulas
GET /api/formulas?artist=Cleo%20Vance
```

**Response `200 OK`**
```json
[
  {
    "id": 1,
    "name": "Midnight Oxide",
    "artist": "Cleo Vance",
    "finish": "MATTE",
    "components": [
      {
        "pigmentName": "Carbon Black",
        "amountMl": 20.0
      },
      {
        "pigmentName": "Prussian Blue",
        "amountMl": 5.0
      }
    ]
  }
]
```

---

#### `GET /api/formulas/{name}`
Retrieve a single formula by its exact name.

**Path Parameters**

| Parameter | Type | Description |
|-----------|------|-------------|
| `name` | string | Exact formula name |

**Response `200 OK`** - same shape as a single item in the list above.

**Response `404 Not Found`**
```json
{
  "detail": "Formula not found with name: testing",
  "instance": "/api/formulas/testing",
  "status": 404,
  "title": "Formula Not Found",
  "type": "/errors/formula-not-found",
  "timestamp": "2026-03-25T06:17:50.972720741Z"
}
```

---

#### `POST /api/formulas`
Create a new formula.

**Request Body** (`application/json`)

| Field | Type | Required | Constraints |
|-------|------|----------|-------------|
| `name` | string | Yes | Must be unique; not blank |
| `artist` | string | Yes | Not blank |
| `finish` | string | Yes | One of: `MATTE`, `GLOSS`, `SATIN` |
| `components` | array | Yes | At least one entry required |
| `components[].pigmentName` | string | Yes | Not blank |
| `components[].amountMl` | number | Yes | Must be greater than `0` |

**Example Request**
```json
{
  "name": "Midnight Oxide",
  "artist": "Cleo Vance",
  "finish": "MATTE",
  "components": [
    {
      "pigmentName": "Carbon Black",
      "amountMl": 20.0
    },
    {
      "pigmentName": "Prussian Blue",
      "amountMl": 5.0
    }
  ]
}
```

**Response `201 Created`** - the saved formula with its generated `id`.

**Response `409 Conflict`** - name already exists.

**Response `422 Unprocessable Entity`** - validation failure.
```json
{
    "detail": "One or more fields failed validation",
    "instance": "/api/formulas",
    "status": 422,
    "title": "Validation Failed",
    "type": "/errors/validation-failed",
    "timestamp": "2026-03-25T06:27:00.575670836Z",
    "fieldErrors": {
        "components": "Formula must have at least one component"
    }
}
```

---

#### `PUT /api/formulas/{name}`
Fully replace an existing formula. Provide the current name in the path.
You may supply a different `name` in the body to rename the formula.

**Path Parameters**

| Parameter | Type | Description |
|-----------|------|-------------|
| `name` | string | Current formula name |

**Request Body** - same shape as `POST /api/formulas`.

**Response `200 OK`** - the updated formula.

**Response `404 Not Found`** - formula with path `name` does not exist.

**Response `409 Conflict`** - new name (from body) conflicts with another existing formula.

**Response `422 Unprocessable Entity`** - validation failure.

---

#### `DELETE /api/formulas/{name}`
Permanently delete a formula and all its components.

**Path Parameters**

| Parameter | Type | Description |
|-----------|------|-------------|
| `name` | string | Exact formula name |

**Response `204 No Content`** - successfully deleted.

**Response `404 Not Found`** - formula does not exist.

---

## Finish Values

| Value | Description |
|-------|-------------|
| `MATTE` | Flat, non-reflective |
| `GLOSS` | Shiny, high-shine |
| `SATIN` | Soft sheen |

---

## Validation Rules

| Rules | HTTP Status |
|-------|-------------|
| `name` is required and not blank | `422` |
| `artist` is required and not blank | `422` |
| `finish` must be `MATTE`, `GLOSS`, or `SATIN` | `422` |
| At least one component is required | `422` |
| Each component `pigmentName` not blank | `422` |
| Each component `amountMl` > 0 | `422` |
| Formula `name` must be unique on create | `409` |
| New `name` must not conflict on rename | `409` |

---
