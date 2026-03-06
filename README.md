# API Styles Practice — REST & GraphQL (Concise)

This project demonstrates two API styles (REST and GraphQL) implemented on the same domain model (User) using Spring Boot + Spring Data JPA.

Quick overview
- REST: standard HTTP endpoints implemented in `UserRESTController`.
- GraphQL: single `/graphql` endpoint with schema in `src/main/resources/graphql/schema.graphqls` and resolvers in `UserGraphQLController`.
- Shared service & persistence: `UserService` and `UserRepo` (JPA) operate on the `User` entity.

REST endpoints (high level)
- POST /add-user — create user (body: JSON with name and email)
- GET /users — list users
- PUT /update-user — update user (body includes id)
- DELETE /delete-user/{id} — delete user

GraphQL (high level)
- Schema defines type `User` and operations:
  - Queries: `users`, `user(id: ID)`
  - Mutations: `createUser(name,email)`, `updateUser(id,...)`, `deleteUser(id)`
- GraphQL resolver methods live in `UserGraphQLController` and delegate to `UserService`.

How to run (Windows / cmd.exe)
1. Ensure Java 21 and a database are available (application.properties default points to PostgreSQL).
2. Start app from project root:

   mvnw.cmd spring-boot:run

Quick examples (curl)
- REST: create user

  curl -H "Content-Type: application/json" -X POST -d "{\"name\":\"Alice\",\"email\":\"a@ex.com\"}" http://localhost:8080/add-user

- GraphQL: query users

  curl -H "Content-Type: application/json" -X POST -d "{\"query\":\"{ users { id name email role } }\"}" http://localhost:8080/graphql

Notes & suggested improvements (short)
- REST responses are simple message maps; consider returning proper HTTP status codes and resource DTOs.
- Add validation (`@Valid`) and global error handling for robustness.
- For local tests, consider adding H2 as a test dependency so tests run without PostgreSQL.

File map (quick)
- `User.java` — JPA entity
- `UserRepo.java` — JPA repository
- `UserService.java` — business logic (used by both APIs)
- `UserRESTController.java` — REST endpoints
- `UserGraphQLController.java` — GraphQL resolvers
- `src/main/resources/graphql/schema.graphqls` — GraphQL schema

