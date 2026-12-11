# Hotel Management Application

A RESTful backend application built with **Java 25 and Spring Boot** for managing hotel information. The application provides APIs to create, retrieve, search, update, and delete hotel records, with PostgreSQL used for persistent data storage.

The project follows a layered architecture, separating HTTP request handling, business logic, data access, and entity models.

## Tech Stack

| Technology | Purpose |
|---|---|
| Java 25 | Programming language |
| Spring Boot 4.0.10 | Backend application framework |
| Spring Web MVC | REST API development |
| Spring Data JPA | Database operations |
| Hibernate | ORM |
| PostgreSQL | Relational database |
| Jakarta Validation | Request validation |
| Lombok | Boilerplate code reduction |
| Maven | Dependency and build management |

## Features

- **Create Hotel:** Register a new hotel with its name, city, address, and rating.
- **Retrieve Hotels:** Retrieve all registered hotels or find a hotel using its ID.
- **Search Hotels:** Find a hotel by name, ignoring case differences.
- **Update Hotel:** Modify existing hotel information.
- **Delete Hotel:** Remove a hotel record using its ID.
- **Request Validation:** Validate hotel names and city fields using Jakarta Bean Validation.
- **Duplicate Prevention:** Prevent hotel creation when a hotel with the same name already exists.
- **Database Persistence:** Store hotel information in PostgreSQL using Spring Data JPA.
- **DTO-based Responses:** Separate API request and response structures from database entities.

## Project Structure

```text
HotelManagementApplication/
│
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com/mickey/HotelManagementApplication/
│   │   │       │
│   │   │       ├── controller/
│   │   │       │   └── HotelController.java
│   │   │       │
│   │   │       ├── dto/
│   │   │       │   ├── CreateHotelRequest.java
│   │   │       │   ├── UpdateHotelRequest.java
│   │   │       │   └── HotelResponse.java
│   │   │       │
│   │   │       ├── entity/
│   │   │       │   └── Hotel.java
│   │   │       │
│   │   │       ├── repository/
│   │   │       │   └── HotelRepository.java
│   │   │       │
│   │   │       ├── service/
│   │   │       │   └── HotelService.java
│   │   │       │
│   │   │       └── HotelManagementApplication.java
│   │   │
│   │   └── resources/
│   │       └── application.yaml
│   │
│   └── test/
│
├── .mvn/
├── mvnw
├── mvnw.cmd
├── pom.xml
└── README.md
```

## Architecture

The application follows a layered architecture:

```text
              Client
                |
                v
          HotelController
                |
                v
           HotelService
                |
                v
         HotelRepository
                |
                v
            PostgreSQL
```

**Controller Layer:** Handles incoming HTTP requests and returns appropriate HTTP responses.

**Service Layer:** Contains hotel-related business logic, including creation, retrieval, updating, and deletion.

**Repository Layer:** Uses Spring Data JPA to interact with the PostgreSQL database.

**Entity Layer:** Defines the Hotel database entity.

**DTO Layer:** Defines request and response objects used by the REST API.

## Hotel Entity

The `Hotel` entity contains the following fields:

| Field | Type | Description |
|---|---|---|
| id | Long | Unique hotel identifier |
| name | String | Hotel name |
| city | String | Hotel location |
| address | String | Hotel address |
| rating | float | Hotel rating |
| isAvailable | boolean | Hotel availability status |

Hotel names are configured as unique, and availability is initialized to `true` when creating a hotel through the service.

## API Endpoints

Base URL:

```text
http://localhost:8080/hotels
```

| Method | Endpoint | Description |
|---|---|---|
| POST | `/hotels` | Create a hotel |
| GET | `/hotels/all` | Retrieve all hotels |
| GET | `/hotels/{id}` | Retrieve a hotel by ID |
| GET | `/hotels/search/{name}` | Search a hotel by name |
| PUT | `/hotels/{id}` | Update a hotel |
| DELETE | `/hotels/{id}` | Delete a hotel |

### 1. Create Hotel

```http
POST /hotels
Content-Type: application/json
```

Request body:

```json
{
  "name": "Grand Palace",
  "city": "Kolkata",
  "address": "Park Street, Kolkata",
  "rating": 4.5
}
```

Expected response status: `201 Created`

### 2. Get All Hotels

```http
GET /hotels/all
```

Retrieves the list of registered hotels.

### 3. Get Hotel by ID

```http
GET /hotels/1
```

Retrieves a hotel using its unique identifier.

### 4. Search Hotel by Name

```http
GET /hotels/search/Grand%20Palace
```

Searches for a hotel using its name without case sensitivity.

### 5. Update Hotel

```http
PUT /hotels/1
Content-Type: application/json
```

Request body:

```json
{
  "city": "Durgapur",
  "address": "City Centre, Durgapur",
  "rating": 4.8
}
```

Updates the city, address, and rating of an existing hotel.

### 6. Delete Hotel

```http
DELETE /hotels/1
```

Deletes the hotel record.

Expected response status: `204 No Content`

## Getting Started

### Prerequisites

Make sure the following are installed:

- Java Development Kit (JDK) 25
- PostgreSQL
- Git
- IntelliJ IDEA or another Java IDE

### 1. Clone the Repository

```bash
git clone https://github.com/MickeyBro19/HotelManagementApplication.git
```

Navigate into the project:

```bash
cd HotelManagementApplication
```

### 2. Create a PostgreSQL Database

Open PostgreSQL and create a database:

```sql
CREATE DATABASE hotel_management;
```

### 3. Configure Environment Variables

The application imports an optional `.env` file from the project root using Spring Boot's configuration import support.

Create a `.env` file in the root directory:

```properties
PG_DB=hotel_management
PG_USER=postgres
PG_PASS=your_password
```

Replace the username and password with your PostgreSQL credentials.

**Important:** Do not commit `.env` or expose database credentials in your repository.

### 4. Run the Application

On Windows:

```powershell
.\mvnw.cmd spring-boot:run
```

On Linux or macOS:

```bash
./mvnw spring-boot:run
```

The application will start on:

```text
http://localhost:8080
```

## Database Configuration

The database connection is configured through `application.yaml`.

```yaml
spring:
  application:
    name: HotelManagementApplication

  config:
    import: optional:file:.env[.properties]

  datasource:
    url: jdbc:postgresql://localhost:5432/${PG_DB}
    username: ${PG_USER}
    password: ${PG_PASS}

  jpa:
    show-sql: true
    hibernate:
      ddl-auto: update
```

Hibernate automatically updates the database schema based on the entity definitions.

## Running Tests

Execute the Maven test lifecycle:

```bash
./mvnw test
```

On Windows:

```powershell
.\mvnw.cmd test
```

## Future Improvements

Potential enhancements for the application include:

- Global exception handling with consistent API error responses.
- Pagination and sorting for hotel listings.
- Advanced search by city and rating.
- Dedicated service and controller unit tests.
- Improved validation for hotel ratings and addresses.
- Spring Security with JWT-based authentication.
- Docker Compose support for running the application with PostgreSQL.

## License

This project is licensed under the MIT License.
---

**Author:** [MickeyBro19](https://github.com/MickeyBro19)

**Repository:** [HotelManagementApplication](https://github.com/MickeyBro19/HotelManagementApplication)