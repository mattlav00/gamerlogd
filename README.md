# GamerLogd - Backend API

Backend RESTful API for **GamerLogd**, a video game logging and review platform inspired by Letterboxd.
This service handles user libraries, game catalogs, and reviews through a robust layered architecture.

## 🛠️ Tech Stack

*   **Language:** Java 17
*   **Framework:** Spring Boot 3
*   **Database:** PostgreSQL (Containerized via Docker)
*   **ORM:** Spring Data JPA / Hibernate
*   **Build Tool:** Maven

## 🏗️ Architecture

The application is built following a strict **N-Tier Layered Architecture** to ensure separation of concerns and maintainability:

*   **Controllers:** REST API endpoints handling HTTP requests and responses.
*   **Services:** Core business logic and transaction management.
*   **Repositories:** Data access layer utilizing Spring Data JPA derived queries.
*   **Models:** JPA Entities mapping directly to PostgreSQL tables.
*   **DTOs:** Immutable Java Records (Request/Response) to ensure data encapsulation and prevent infinite recursion.

## ⚙️ Key Features

*   **Game Catalog:** Browse games by title, genre, or platform.
*   **User Diary (Logs):** Users can add games to their personal backlog, mark them as playing, or completed, tracking total hours played.
*   **Review System:** Users can write detailed reviews, assign ratings, and log specific achieved endings.
*   **Global Exception Handling:** Clean and standardized JSON error responses via `@ControllerAdvice`.

## 🚀 Getting Started

### Prerequisites
*   JDK 17 or higher
*   Docker & Docker Compose (for PostgreSQL)
*   Maven

### Installation & Run

1.  **Clone the repository:**
    ```bash
    git clone [https://github.com/mattiav00/gamerlogd-backend.git](https://github.com/mattiav00/gamerlogd-backend.git)
    cd gamerlogd-backend
    ```

2.  **Start the database:**
    Ensure Docker is running, then spin up the PostgreSQL container (requires a standard `docker-compose.yml` configuration).

3.  **Configure environment:**
    Verify your database credentials in `src/main/resources/application.properties`.
    *(Note: The database schema is automatically generated on startup via Hibernate DDL-auto).*

4.  **Run the application:**
    ```bash
    ./mvnw spring-boot:run
    ```

The API will be available at `http://localhost:8080/api/`.