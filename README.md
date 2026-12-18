# Theater Booking System

A theater booking application built with Kotlin and Spring Boot.

## Technologies
- Kotlin
- Java 21
- Spring Boot
- Spring MVC
- Thymeleaf
- Spring Data JPA
- H2 Database
- Maven

## Run the application

Start the application from IntelliJ IDEA or run:

```bash
mvn spring-boot:run
```

Open the application at:

http://localhost:8080/

## Database

The application uses an H2 file-based database.

H2 Console:

http://localhost:8080/h2-console

Connection details:
- JDBC URL: `jdbc:h2:file:./theater`
- Username: `sa`
- Password: (empty)

## Initialize the database

Visit:

http://localhost:8080/bootstrap

This creates and saves the initial theater seats in the database.