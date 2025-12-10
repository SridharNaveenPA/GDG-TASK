# ITEM — Item Management Service

A simple Spring Boot REST API to manage Items (CRUD) using Spring Data JPA and H2 in-memory database.

## What the project does

ITEM is a minimal RESTful service that exposes CRUD operations for an Item entity backed by JPA. It includes a simple exception handler for missing items and H2 console support for local development.

## Quick start

### Prerequisites

- Java 17 (project uses `<java.version>17</java.version>` in [pom.xml](pom.xml))
- Git (optional)
- Maven wrapper is included — no system Maven required.

### Run with Maven wrapper

From project root (Windows):

```bash
.\mvnw.cmd spring-boot:run
```

Unix/mac:

```bash
./mvnw spring-boot:run
```

The application will start on port 8080 by default.
### Configuration

Application properties are in [src/main/resources/application.properties](src/main/resources/application.properties). H2 console is enabled at `/h2-console`. You can change datasource settings there.

Links:
- [src/main/resources/application.properties](src/main/resources/application.properties)

## API documentation

Controller: [`GDG.ITEM.Controller.ItemController`](src/main/java/GDG/ITEM/Controller/ItemController.java)

Service: [`GDG.ITEM.Service.ItemService`](src/main/java/GDG/ITEM/Service/ItemService.java)

Repository: [`GDG.ITEM.Repository.ItemRepository`](src/main/java/GDG/ITEM/Repository/ItemRepository.java)

Global exception handling: [`GDG.ITEM.GlobalExceptionHandler`](src/main/java/GDG/ITEM/GlobalExceptionHandler.java)

### Model

Item entity: [`GDG.ITEM.Entity.Item`](src/main/java/GDG/ITEM/Entity/Item.java)

Fields:
- id: Long (generated)
- name: String
- price: double
- category: String
- availability: boolean

Example JSON:

```json
{
  "id": 1,
  "name": "Example Item",
  "price": 9.99,
  "category": "general",
  "availability": true
}
```

### Endpoints

Base path: /item (see [`GDG.ITEM.Controller.ItemController`](src/main/java/GDG/ITEM/Controller/ItemController.java))

- GET /item
    - Returns list of all items.
- GET /item/{id}
    - Returns item by id. Missing id -> 404 with message from [`GDG.ITEM.ItemNotFoundException`](src/main/java/GDG/ITEM/ItemNotFoundException.java) handled by [`GDG.ITEM.GlobalExceptionHandler`](src/main/java/GDG/ITEM/GlobalExceptionHandler.java).
- POST /item
    - Create a new item. Provide JSON body (without id or id null).
- PUT /item/{id}
    - Update existing item by id. Returns updated item or 404 if not found.
- DELETE /item/{id}
    - Delete item by id. Returns confirmation string.

### Sample requests & responses

Create:

```bash
curl -X POST http://localhost:8080/item \
  -H "Content-Type: application/json" \
  -d '{"name":"Notebook","price":4.5,"category":"stationery","availability":true}'
```

Response (201/200 depending on controller config — current controller returns saved entity):

```json
{
  "id": 1,
  "name": "Notebook",
  "price": 4.5,
  "category": "stationery",
  "availability": true
}
```

Get all:

```bash
curl http://localhost:8080/item
```

Get single (found):

```bash
curl http://localhost:8080/item/1
```

Get single (not found) -> 404 with body:

```
Item with id 999 not found
```

Update:

```bash
curl -X PUT http://localhost:8080/item/1 \
  -H "Content-Type: application/json" \
  -d '{"name":"Notebook XL","price":6.0,"category":"stationery","availability":true}'
```

Delete:

```bash
curl -X DELETE http://localhost:8080/item/1
```

Response:

```
Deleted Successfully
```
src/main/resources/application.properties)
- [`GDG.ITEM.ItemApplicationTests`](src/test/java/GDG/ITEM/ItemApplicationTests.java)

---
### Contact
sridharnaveen1606@gmail.com
Phone : 8807274262

