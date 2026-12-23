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
- Filter by course using a JPA derived query method
- Filter by course and department using a native SQL query
- MySQL persistence using Spring Data JPA and Hibernate
- Input validation using '@Valid', '@NotBlank', and '@Email'
- Centralized exception handling using '@RestControllerAdvice'
- Layered architecture: Controller, Service, Repository

## Database setup
Create the database in MySQL:

```sql
CREATE DATABASE student_db;
```

Configure your database connection using these environment variables:

-spring.datasource.url = jdbc:mysql://localhost:3306/student_db

-spring.datasource.username = (set this to your username)

-spring.datasource.password = set this to your local MySQL password)


## Run the application
1. Open the project in IntelliJ IDEA.
2. Ensure Java 21 is configured.
3. Create the 'student_db' database.
4. Set your MySQL credentials.
5. Run 'StudentManagementApplication.java'.

The API runs at 'http://localhost:8080'.

## API endpoints

| Method | Endpoint | Description |
|---|---|---|
| POST | '/students' | Add a student |
| GET | '/students' | Get all students |
| GET | '/students/{id}' | Get a student by ID |
| PUT | '/students/{id}' | Update a student |
| DELETE | '/students/{id}' | Delete a student |
| GET | '/students/course/{course}' | Filter by course |
| GET | '/students/filter?course=Java&department=CSE' | Filter by course and department |

## Sample JSON request

```json
{
  "name": "Roshni",
  "email": "Roshni4@gmail.com",
  "course": "Springboot",
  "department": "CSE"
}
```

Use Postman to test the endpoints. For POST and PUT, choose **Body → raw → JSON**.
