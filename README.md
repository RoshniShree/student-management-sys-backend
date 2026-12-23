# Student Management System Backend

A backend REST API built with Java 21 and Spring Boot to manage student records.

## Technologies
- Java 21
- Spring Boot
- Spring Data JPA
- Hibernate
- MySQL
- Maven
- Postman

## Features
- Create, read, update, and delete student records
- MySQL persistence using Spring Data JPA and Hibernate
- Input validation using `@Valid`, `@NotBlank`, and `@Email`
- Centralized exception handling using `@RestControllerAdvice`
- Layered architecture: Controller, Service, Repository

## Database setup
Create the database in MySQL:

```sql
CREATE DATABASE student_db;
```

Configure your database connection using these environment variables:
- `DB_URL` (default: `jdbc:mysql://localhost:3306/student_db`)
- `DB_USERNAME` (default: `root`)
- `DB_PASSWORD` (set this to your local MySQL password)

The placeholder `CHANGE_ME` in `application.properties` must be replaced locally or supplied through `DB_PASSWORD`. Do not commit real database credentials.

## Run the application
1. Open the project in IntelliJ IDEA.
2. Ensure Java 21 is configured.
3. Create the `student_db` database.
4. Set your MySQL credentials.
5. Run `StudentManagementApplication.java`.

The API runs at `http://localhost:8080`.

## API endpoints

| Method | Endpoint | Description |
|---|---|---|
| POST | `/students` | Add a student |
| GET | `/students` | Get all students |
| GET | `/students/{id}` | Get a student by ID |
| PUT | `/students/{id}` | Update a student |
| DELETE | `/students/{id}` | Delete a student |

## Sample JSON request

```json
{
  "name": "Arun",
  "email": "arun@gmail.com",
  "course": "Java"
}
```

Use Postman to test the endpoints. For POST and PUT, choose **Body → raw → JSON**.
