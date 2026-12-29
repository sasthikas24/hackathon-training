# Assignment 9 — Logging and Monitoring

## Project Overview
This project demonstrates logging and basic monitoring in a Spring Boot application using SLF4J.

The application implements different log levels, request correlation IDs, validation error logging, service failure logging, and an application health endpoint.

## Technologies Used
- Java 17
- Spring Boot 3.5.7
- Maven
- SLF4J
- Spring Boot Actuator
- VS Code
- PowerShell

## Project Structure

```text
assignment-9-logging-monitoring/
├── pom.xml
├── README.md
├── src/
│   └── main/
│       ├── java/com/hackathon/logging/
│       │   ├── LoggingApplication.java
│       │   ├── TaskController.java
│       │   ├── TaskService.java
│       │   ├── RequestIdFilter.java
│       │   └── GlobalExceptionHandler.java
│       └── resources/
│           └── application.properties
└── submission/
    ├── sample-sanitized-log.txt
    ├── monitoring-checklist.md
    ├── test-output.txt
    └── output-screenshot.png
```

## Implemented Features

1. **SLF4J Logging:** Added logging using LoggerFactory.
2. **Log Levels:**
   - INFO – Application startup and successful operations.
   - WARN – Validation failures.
   - ERROR – Service failures.
3. **Request Correlation ID:** Added request IDs using a servlet filter and MDC.
4. **Log Sanitization:** Avoided logging passwords, tokens, credentials and unnecessary personal information.
5. **Health Monitoring:** Added Spring Boot Actuator health endpoint.

## API Testing

| Test | Endpoint | Expected Result |
|---|---|---|
| Successful task | POST /api/tasks | HTTP 200 |
| Invalid input | POST /api/tasks | HTTP 400 |
| Service failure | POST /api/tasks | HTTP 500 |
| Health check | GET /actuator/health | UP |

## How to Run

### 1. Build the project

```bash
mvn clean package
```

### 2. Start the application

```bash
mvn spring-boot:run
```

### 3. Check application health

```bash
Invoke-RestMethod http://localhost:8080/actuator/health
```

## Monitoring Checklist

The production monitoring checklist covers:

- Application availability and uptime.
- API response time and latency.
- HTTP errors and application failures.
- CPU, memory, JVM and disk usage.
- Log security and monitoring alerts.

Refer to `submission/monitoring-checklist.md` for the complete checklist.

## Submission Evidence

The `submission` folder contains:

- Sample sanitized log extract.
- Production monitoring checklist.
- Test command and expected output documentation.
- Application output screenshot.

**Note:** The output screenshot should be replaced with an actual screenshot captured during application execution.

## Conclusion

Successfully implemented SLF4J logging and basic monitoring in a Spring Boot application. Tested successful requests, validation failures, service failures and application health. Implemented request correlation IDs to support troubleshooting and diagnostic logging.