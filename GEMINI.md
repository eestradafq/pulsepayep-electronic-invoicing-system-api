# Gemini Code Assistant Context

This document provides context for the Gemini code assistant to understand the project structure, technologies, and conventions.

## Project Overview

This project is a Spring Boot-based API for an electronic invoicing system. It follows a hexagonal architecture pattern, separating domain logic from application and infrastructure concerns.

### Key Technologies:

*   **Backend Framework:** Spring Boot 3.5.5
*   **Language:** Java 21
*   **Database:** Spring Data JPA with SQL Server
*   **Authentication:** Spring Security with JWT
*   **Code Quality:** Spotless, Checkstyle, PMD, SpotBugs, Jacoco
*   **Mapping:** MapStruct
*   **Build Tool:** Gradle

### Architecture:

The project is structured as follows:

*   `application`: Contains the application services and use cases.
*   `domain`: Represents the core business logic, including models, ports (interfaces), and exceptions.
*   `infrastructure`: Handles external concerns like database persistence, REST controllers, and other external integrations.

## Building and Running

### Build the project:

```bash
./gradlew build
```

### Run the application:

```bash
./gradlew bootRun
```

### Run tests:

```bash
./gradlew test
```

## Development Conventions

### Code Style:

The project uses Spotless with the Google Java Format to enforce a consistent code style.

### Static Analysis:

The project uses Checkstyle, PMD, and SpotBugs to identify potential bugs and code quality issues.

### Testing:

The project uses JUnit 5 for unit and integration testing. Jacoco is used for code coverage analysis.
