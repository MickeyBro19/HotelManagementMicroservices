# Hotel Management Microservices

A backend application built with **Java and Spring Boot**, structured around independent services to demonstrate the fundamentals of microservice architecture and inter-service REST communication.

The project separates hotel management and hotel ratings into two Spring Boot applications. Each service manages its own data, while the Hotel Management Service communicates with the Rating Service to retrieve rating information and return a combined hotel response.

## Architecture

The application currently consists of two independent services.

```text
                Client
                  |
                  |
                  v
        +---------------------+
        |  Hotel Management   |
        |       Service       |
        |                     |
        |  Hotel CRUD APIs    |
        +---------------------+
                  |
                  | HTTP REST
                  |
                  v
        +---------------------+
        |    Rating Service   |
        |                     |
        |  Rating CRUD Logic  |
        +---------------------+

           |              |
           v              v
      Hotel Database   Rating Database
```

### Services

| Service | Responsibility | Port |
|---|---|---|
| Hotel Management Service | Hotel creation, retrieval, updating and deletion | 8080 |
| Rating Service | Creating, updating and retrieving hotel ratings | 8081 |

Each service maintains its own database configuration and data ownership.

### 1. Hotel Management Service

The Hotel Management Service is responsible for managing hotel information.

**Responsibilities:**
- Create new hotel records.
- Retrieve all available hotel records.
- Retrieve a hotel using its ID.
- Search for a hotel by name.
- Update hotel information.
- Delete a hotel.
- Retrieve hotel ratings through the Rating Service.

**Hotel data includes:**
- ID
- Name
- City
- Address
- Availability status

The Hotel entity does not store rating information. Instead, the service retrieves rating information from the Rating Service when fetching individual hotel details or the hotel collection.

### 2. Rating Service

The Rating Service independently manages hotel rating information.

**Responsibilities:**
- Create a rating for a hotel.
- Update an existing rating.
- Retrieve a rating using the associated hotel ID.
- Persist rating information independently of the Hotel Management Service.

**Rating data includes:**
- ID
- Hotel ID
- Actual hotel rating

The Rating Service does not maintain a JPA relationship with the Hotel entity. It identifies a hotel using its ID.

## Technology Stack

| Technology | Purpose |
|---|---|
| Java 25 | Programming language |
| Spring Boot 4.0.10 | Backend application framework |
| Spring Web MVC | REST API development |
| Spring Data JPA | Database persistence |
| Hibernate | ORM |
| PostgreSQL | Relational database |
| RestTemplate | Inter-service HTTP communication |
| Maven | Dependency management and build |
| Jakarta Validation | Request validation |
| Lombok | Reducing boilerplate code |

## Project Structure

```text
HotelManagementMicroservices/
│
├── HotelManagementApplication/
│   ├── src/
│   │   ├── main/
│   │   │   ├── java/
│   │   │   │   └── com/mickey/HotelManagementApplication/
│   │   │   │       ├── communicator/
│   │   │   │       ├── controller/
│   │   │   │       ├── dto/
│   │   │   │       ├── entity/
│   │   │   │       ├── repository/
│   │   │   │       └── service/
│   │   │   └── resources/
│   │   │       └── application.yaml
│   │   └── test/
│   ├── pom.xml
│   └── mvnw
│
├── RatingServiceApplication/
│   ├── src/
│   │   ├── main/
│   │   │   ├── java/
│   │   │   │   └── com/mickey/RatingServiceApplication/
│   │   │   │       ├── controller/
│   │   │   │       ├── dto/
│   │   │   │       ├── entity/
│   │   │   │       ├── repository/
│   │   │   │       └── service/
│   │   │   └── resources/
│   │   │       └── application.yaml
│   │   └── test/
│   ├── pom.xml
│   └── mvnw
│
├── .gitignore
├── LICENSE
└── README.md
```

## Prerequisites

Make sure the following are installed:

- JDK 25
- PostgreSQL
- Git
- IntelliJ IDEA or another Java IDE

Both applications use separate database configurations.

## Database Configuration

Create two PostgreSQL databases:

```sql
CREATE DATABASE hotelmanagement;
CREATE DATABASE ratingservice;
```

Configure the database credentials for each service.

Both applications load environment variables from an optional `.env` file in their respective project directories.

Example configuration:

```env
PG_DB=hotelmanagement
PG_USER=postgres
PG_PASS=your_password
```

For the Rating Service, use:

```env
PG_DB=ratingservice
PG_USER=postgres
PG_PASS=your_password
```

Do not commit actual database passwords or other sensitive credentials to GitHub.

## Running the Applications

Both services must be running for the complete hotel-and-rating retrieval workflow.

### Step 1: Start the Rating Service

Open a terminal:

```powershell
cd RatingServiceApplication
```

Run:

```powershell
.\mvnw.cmd spring-boot:run
```

The Rating Service starts on:

```text
http://localhost:8081
```

### Step 2: Start the Hotel Management Service

Open another terminal:

```powershell
cd HotelManagementApplication
```

Run:

```powershell
.\mvnw.cmd spring-boot:run
```

The Hotel Management Service starts on:

```text
http://localhost:8080
```

The Hotel Service communicates with the Rating Service using the configured base URL:

```yaml
services:
  rating:
    base-url: http://localhost:8081
```

## API Reference

### Hotel Management Service

Base URL:

```text
http://localhost:8080
```

| Method | Endpoint | Description |
|---|---|---|
| POST | `/hotels` | Create a hotel |
| GET | `/hotels/all` | Retrieve all hotels |
| GET | `/hotels/{id}` | Retrieve a hotel by ID |
| GET | `/hotels/search/{name}` | Search hotel by name |
| PUT | `/hotels/{id}` | Update hotel information |
| DELETE | `/hotels/{id}` | Delete a hotel |

### Rating Service

Base URL:

```text
http://localhost:8081
```

| Method | Endpoint | Description |
|---|---|---|
| POST | `/ratings` | Create or update a hotel rating |
| GET | `/ratings/hotel/{hotelId}` | Retrieve rating by hotel ID |

## Example API Workflow

The following workflow demonstrates how the two services communicate.

### 1. Create a hotel

**POST** `/hotels`

```json
{
  "name": "Grand Palace",
  "city": "Kolkata",
  "address": "Park Street"
}
```

The Hotel Management Service stores the hotel and returns its ID.

### 2. Submit a rating

**POST** `/ratings`

```json
{
  "hotelId": 1,
  "hotelActualRating": 4.5
}
```

The Rating Service stores the rating independently.

### 3. Retrieve the hotel with its rating

**GET** `/hotels/1`

Example response:

```json
{
  "id": 1,
  "name": "Grand Palace",
  "city": "Kolkata",
  "address": "Park Street",
  "rating": 4.5,
  "available": true
}
```

The Hotel Management Service retrieves the hotel from its own database, makes an HTTP request to the Rating Service, and combines the returned information into one response.

The `rating` field in this response is composed at the API layer. It is not persisted in the Hotel database.

## Concepts Practiced

This project is intended to explore practical backend engineering concepts:

- Separating application responsibilities into independent services.
- Service-specific data ownership.
- REST API development using Spring Boot.
- Inter-service communication using `RestTemplate`.
- DTO-based request and response handling.
- Persistence using Spring Data JPA and PostgreSQL.
- Constructor-based dependency injection.
- Request validation.
- Basic configuration management using environment variables.
- Combining data from multiple services to construct an API response.

## Current Scope

This is a learning-oriented microservices project focused on understanding service boundaries, persistence ownership and synchronous REST communication.

The current implementation uses local PostgreSQL connections and direct HTTP communication between services. Container orchestration, service discovery, API gateway, distributed tracing and resilience mechanisms are not part of the current implementation.

## Future Improvements

Potential improvements as the project evolves:

- Dockerfiles for both services.
- Docker Compose for application and database orchestration.
- Service-to-service communication through Docker networking.
- Centralized exception handling.
- Improved handling of unavailable downstream services.
- Batch-based rating retrieval to avoid one HTTP request per hotel.
- Database-level uniqueness constraints for hotel ratings.
- Integration testing of inter-service communication.
- Automated build and test workflows using GitHub Actions.

## License

This project is licensed under the MIT License. See the [LICENSE](LICENSE) file for details.
