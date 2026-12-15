# Day 26 – Spring Boot Fundamentals

## Project: Blog Service

### 1. Objective

To understand the fundamentals of Spring Boot by developing a simple Blog Service application.

The project demonstrates Spring Boot application structure, dependency injection, layered architecture, externalized configuration, YAML profiles, Spring Boot Actuator, and debug condition evaluation.

### 2. Technologies Used

- Java 17
- Spring Boot 3.5.6
- Maven
- Spring Web
- Spring Boot Actuator
- Spring Boot DevTools
- YAML configuration

### 3. Project Structure

```text
BlogService/
├── pom.xml
├── README.md
└── src/
    └── main/
        ├── java/com/hcl/blog/
        │   ├── BlogApplication.java
        │   ├── config/
        │   │   └── AppProperties.java
        │   ├── controller/
        │   │   └── BlogController.java
        │   ├── service/
        │   │   └── BlogService.java
        │   └── repository/
        │       └── BlogRepository.java
        └── resources/
            ├── application.yml
            ├── application-dev.yml
            └── application-prod.yml
```

### 4. Features Implemented

**Spring Boot Application**
- Created the main application using `@SpringBootApplication`.
- Configured and launched the application using Spring Boot.

**Layered Architecture**
- Controller layer handles HTTP requests.
- Service layer contains business logic.
- Repository layer manages in-memory blog post data.

**Externalized Configuration**
- Used `@ConfigurationProperties(prefix = "app")`.
- Configured application properties:
  - `app.name`
  - `app.message`
  - `app.max-posts`

**Profile-Based Configuration**
- Created development and production YAML profiles.
- `application-dev.yml` configures development settings.
- `application-prod.yml` configures production settings.
- Demonstrated profile-specific maximum post limits.

**Spring Boot Actuator**
- Enabled health and info endpoints.
- Used Actuator to inspect application status.

**Debugging**
- Started the application with `--debug`.
- Examined the Spring Boot Conditions Evaluation Report.

### 5. API Endpoints

| HTTP Method | Endpoint | Description |
|---|---|---|
| GET | `/api/blog/posts` | Retrieve blog posts |
| GET | `/api/blog/info` | Retrieve application configuration information |
| GET | `/actuator/health` | Check application health |
| GET | `/actuator/info` | Retrieve application information |

### 6. Configuration Profiles

| Profile | Maximum Posts |
|---|---:|
| Development (`dev`) | 100 |
| Production (`prod`) | 10000 |

The active profile determines which configuration values are loaded.

### 7. Build and Run Instructions

Open PowerShell inside the project directory.

**Validate the Maven project:**

```powershell
mvn validate
```

**Build the application:**

```powershell
mvn clean package
```

**Run with the default configuration:**

```powershell
mvn spring-boot:run
```

**Run with development profile:**

```powershell
mvn spring-boot:run "-Dspring-boot.run.profiles=dev"
```

**Run with production profile:**

```powershell
mvn spring-boot:run "-Dspring-boot.run.profiles=prod"
```

**Run with debug enabled:**

```powershell
mvn spring-boot:run "-Dspring-boot.run.arguments=--debug"
```

### 8. Testing

The application can be tested using a browser or Postman.

Example URLs:

```text
http://localhost:8080/api/blog/posts
http://localhost:8080/api/blog/info
http://localhost:8080/actuator/health
http://localhost:8080/actuator/info
```

The application uses in-memory storage for blog posts.

### 9. Build Output

The Maven build completed successfully.

Generated JAR:

```text
target/blog-service-1.0.0.jar
```

### 10. Learning Outcomes

- Understood the basic structure of a Spring Boot application.
- Learned layered architecture.
- Understood dependency injection and Spring-managed components.
- Learned externalized configuration using YAML.
- Implemented environment-specific profiles.
- Explored Spring Boot Actuator.
- Understood the purpose of the Conditions Evaluation Report.

### Conclusion

Successfully developed and packaged a Spring Boot Blog Service application using Java 17 and Spring Boot 3.5.6. The project demonstrates fundamental Spring Boot concepts, configuration management, profiles, Actuator, and application debugging.