# HMCTS Developer Assessment Tasks API (Spring Boot)

A simple CRUD API for managing tasks — built with **Spring Boot 3**, **Java 17**, **Spring Data JPA**, and **MySQL**.
## Features
- Create, view, update, and delete tasks
- Fields: `title`, `description`, `status`, `dueAt`, `createdAt`
- Pagination & sorting (via `Pageable`)
- Error handling with proper HTTP status codes
- Swagger UI for interactive API docs

## Tech Stack
- Java 17
- Spring Boot 3.5.x
- Spring Data JPA (Hibernate)
- MySQL (via `mysql-connector-j`)
- Lombok
- Springdoc OpenAPI (Swagger)

## Getting Started

### Prerequisites
- JDK 17+
- Maven 3.9+
- MySQL running locally (e.g., via XAMPP, Laragon, or Docker)

### Database Setup
Create a database (for example `hmcts_tasks`):

```sql
CREATE DATABASE hmcts_tasks CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
```

Configure `src/main/resources/application.yml`:

```yaml
spring:
    datasource:
        url: jdbc:mysql://localhost:3306/hmcts_tasks
        username: root
        password: root
    jpa:
        hibernate:
            ddl-auto: update
        show-sql: true
```

### Run the Application

```bash
./mvnw spring-boot:run
```

Or in IntelliJ: **Run → Application.main()**

The API will start on **[http://localhost:8081](http://localhost:8081)**

## API Endpoints

| Method | Endpoint          | Description        |
| ------ | ----------------- | ------------------ |
| GET    | `/api/tasks`      | List tasks (paged) |
| GET    | `/api/tasks/{id}` | Get a single task  |
| POST   | `/api/tasks`      | Create a task      |
| PUT    | `/api/tasks/{id}` | Update a task      |
| DELETE | `/api/tasks/{id}` | Delete a task      |

### Example Request

```bash
curl -X POST http://localhost:8081/api/tasks \
    -H "Content-Type: application/json" \
    -d '{"title": "Lorem ipsum", "description": "Backend with Spring Boot"}'
```

## Swagger UI

Once running, open:
➡️ [http://localhost:8081/swagger-ui.html](http://localhost:8081/swagger-ui.html)

## Postman Collection

A Postman collection is included to test the API endpoints.
Import the `hmcts-tasks-api.postman_collection.json` file.

**Sample Requests:**

- **List Tasks**
    - GET `http://localhost:8081/api/tasks`
- **Create Task**
    - POST `http://localhost:8081/api/tasks`
    - Body:
        ```json
        {
            "title": "Finish HMCTS challenge",
            "description": "Backend with Spring Boot"
        }
        ```
- **Get Task by ID**
    - GET `http://localhost:8081/api/tasks/1`
- **Update Task**
    - PUT `http://localhost:8081/api/tasks/1`
    - Body:
        ```json
        {
            "title": "Finish HMCTS challenge",
            "description": "Add DTOs and tests",
            "completed": true
        }
        ```
- **Delete Task**
    - DELETE `http://localhost:8081/api/tasks/1`

## Running Tests

```bash
./mvnw test
```

## Frontend

A companion frontend (React + Vite) is available in `hmcts-tasks-frontend/`.


