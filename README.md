# Spring Boot API REST - Client Management

REST API for client management built with Spring Boot 4.x

## 📋 Requirements

- Java 21 or higher
- Maven 3.8+
- MySQL 8.0+

## 🚀 Setup

### 1. Clone the repository

```bash
git clone https://github.com/davidvilchez-dev/spring-boot-client-rest-api.git
cd spring-boot-client-rest-api
```

### 2. Create MySQL database

```sql
CREATE DATABASE db_api_rest;
```

### 3. Configure credentials

- Copy `src/main/resources/application.properties.example` to `application.properties`:

```bash
cp src/main/resources/application.properties.example src/main/resources/application.properties
```

- Edit `src/main/resources/application.properties` with your MySQL credentials:

```properties
spring.datasource.username=your_mysql_user
spring.datasource.password=your_mysql_password
```

### 4. Run the application

```bash
mvn spring-boot:run
```

The API will be available at `http://localhost:8080`

## 📚 Endpoints

### Clients

| Method | Endpoint              | Description       |
| ------ | --------------------- | ----------------- |
| GET    | `/api/v1/clients`     | Get all clients   |
| GET    | `/api/v1/client/{id}` | Get client by ID  |
| POST   | `/api/v1/client`      | Create new client |
| PUT    | `/api/v1/client/{id}` | Update client     |
| DELETE | `/api/v1/client/{id}` | Delete client     |

### Usage examples

**Create client:**

```bash
curl -X POST http://localhost:8080/api/v1/client \
  -H "Content-Type: application/json" \
  -d '{
    "name": "John",
    "lastname": "Doe"
  }'
```

**Get all clients:**

```bash
curl http://localhost:8080/api/v1/clients
```

**Get client by ID:**

```bash
curl http://localhost:8080/api/v1/client/1
```

**Update client:**

```bash
curl -X PUT http://localhost:8080/api/v1/client/1 \
  -H "Content-Type: application/json" \
  -d '{
    "name": "John",
    "lastname": "Smith"
  }'
```

**Delete client:**

```bash
curl -X DELETE http://localhost:8080/api/v1/client/1
```

## 🛠️ Technologies

- **Spring Boot 4.x** - Main framework
- **Spring Data JPA** - Data persistence
- **MySQL** - Database
- **Lombok** - Boilerplate code reduction
- **Maven** - Dependency management

## 🏗️ Project structure

```
src/
├── main/
│   ├── java/
│   │   └── com/springboot/apirest/springboot_apirest/
│   │       ├── controller/     # REST Controllers
│   │       ├── entity/         # JPA Entities
│   │       ├── repository/     # Repositories
│   │       ├── service/        # Business services
│   │       └── SpringbootApirestApplication.java
│   └── resources/
│       ├── application.properties.example  # Configuration template
│       └── application.properties          # Configuration (not included in Git)
└── test/
    └── java/                   # Unit tests
```
