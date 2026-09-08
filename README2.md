# Fleet API

A REST API for managing a vehicle fleet, built with Spring Boot as a hands-on learning project — covering layered architecture, JPA/Hibernate persistence, request validation, and the reasoning behind each design decision, not just the syntax.

## Overview

This project started as a way to learn Spring Boot fundamentals by building something concrete: a CRUD API for tracking cars in a fleet (make, model, year, fuel level, seats, trip count). Along the way it became a deliberate exercise in *why* certain patterns exist in real backend systems, not just how to use them.

## Tech Stack

- **Java 21**
- **Spring Boot 3.5.16** (Spring Web, Spring Data JPA, Bean Validation)
- **MySQL** — persistent relational storage
- **Hibernate** — ORM layer, auto schema management (`ddl-auto=update`)
- **Maven** — build and dependency management
- **Postman** — manual endpoint testing

## Architecture

The project follows a strict three-layer separation:

```
Controller  →  Service  →  Repository  →  Database
```

- **Controller** (`CarController`) — handles HTTP only: request/response, path variables, status codes. No business logic lives here.
- **Service** (`CarService` interface + `CarServiceImpl`) — contains the actual business logic (fetch, validate, apply changes, save, delete). Written as an interface + implementation specifically so the controller depends only on the contract, not a concrete class — this keeps the door open for swapping implementations later (e.g. a mock for unit testing) without touching the controller.
- **Repository** (`CarRepository`) — a `JpaRepository<Car, Long>` interface. No method bodies written by hand; Spring Data JPA generates the implementation at runtime.
- **Model** (`Car`) — the JPA entity, mapped directly to the `car` table in MySQL.
- **DTO** (`CarRequest`) — a separate class defining exactly what a client is allowed to send when creating or updating a car.

### Why a separate DTO?

Early versions of this API deserialized incoming JSON directly into the `Car` entity. That meant a client could technically include fields like `id` or `tripCounter` in a request body — values that are meant to be system-controlled (`id` by the database's auto-increment, `tripCounter` by internal business logic), not client-supplied. This is a real vulnerability class called **mass assignment**.

`CarRequest` fixes this s, not by validating and rejecting bad input, but by simply not having those fields at all. There's no setter for Jackson to call, so there's nowhere for a invalid value to land, regardless of what the client sends.

## Endpoints

| Method | Path | Description |
|---|---|---|
| `GET` | `/cars` | Retrieve all cars |
| `GET` | `/cars/{id}` | Retrieve a single car by id — `404` if not found |
| `POST` | `/cars` | Create a new car |
| `PUT` | `/cars/{id}` | Update an existing car — `404` if not found |
| `DELETE` | `/cars/{id}` | Delete a car — `404` if not found |

All "not found" cases return a proper `404` (via `ResponseStatusException`) rather than the default, less meaningful `500`.

## Validation

`CarRequest` fields are validated using Bean Validation, triggered by `@Valid` on the controller's `@RequestBody` parameters:

- `make`, `model` — must not be blank
- `yearMade` — must be `1886` or later
- `fuelLevel` — must be between `0` and `100`
- `numSeats` — must be at least `1`

## Setup

**Requirements:** Java 21, Maven, a local MySQL instance.

1. Create a MySQL database:
   ```sql
   CREATE DATABASE fleetdb;
   ```
2. Configure `src/main/resources/application.properties`:
   ```properties
   spring.application.name=fleet-api-3
   spring.datasource.url=jdbc:mysql://localhost:3306/fleetdb
   spring.datasource.username=root
   spring.datasource.password=your_password_here
   spring.datasource.driver-class-name=com.mysql.cj.jdbc.Driver
   spring.jpa.hibernate.ddl-auto=update
   ```
3. Run the application:
   ```bash
   ./mvnw spring-boot:run
   ```
4. The API will be available at `http://localhost:8080`.

## Example request

**Create a car — `POST /cars`**
```json
{
  "make": "Toyota",
  "model": "Corolla",
  "yearMade": 2022,
  "fuelLevel": 45.5,
  "numSeats": 5
}
```

**Response**
```json
{
  "id": 1,
  "make": "Toyota",
  "model": "Corolla",
  "yearMade": 2022,
  "fuelLevel": 45.5,
  "tripCounter": 0,
  "numSeats": 5
}
```

Note `id` and `tripCounter` are present in the response but were never sent in the request — they're system-assigned, not client-supplied.


## Notes on the learning process

This project went through a real, sometimes messy debugging. Including tracking down a reserved SQL keyword (`year`) causing table-creation failures, an accidental Kotlin-vs-Java project misconfiguration, and a Spring Boot 4 / Jackson 3 breaking change that required deliberately staying on Spring Boot 3.5.x. None of that is hidden in the final code, but it's part of how this was actually built.
