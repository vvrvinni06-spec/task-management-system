# Task Management System

Simple Task Management REST API using Java 17, Spring Boot, JPA, Spring Security (JWT), and MySQL.

Requirements:
- Java 17
- Maven
- MySQL running with a database `task_management_system`

Quick start:

1. Update `src/main/resources/application.properties` with your MySQL credentials and a strong `jwt.secret`.

2. Build and run tests:

```bash
mvn test
```

3. Run the application:

```bash
mvn spring-boot:run
```

API endpoints (partial):
- `POST /api/auth/register` — register user
- `POST /api/auth/login` — authenticate, returns JWT token
- `GET /api/tasks` — list tasks (authenticated)
- `POST /api/tasks` — create task (authenticated)

Import the Postman collection in `postman/TaskManagementSystem.postman_collection.json` to try requests.
