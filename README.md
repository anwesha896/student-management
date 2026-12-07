# Student Management System

A beginner-friendly backend project built using Java, Spring Boot, and MySQL to manage student records through REST APIs.

## About the Project

This project was developed as a hands-on learning experience to understand backend development and how REST APIs interact with databases.

It allows users to add, view, update, and delete student records.

## Technologies Used

- Java
- Spring Boot
- Spring Data JPA
- MySQL
- Maven
- REST APIs

## Features

- Add new student records
- View all students
- Search for a student using their ID
- Update student details
- Delete student records
- Input validation
- Custom validation error handling
- MySQL database integration

## Project Structure

```text
student-management/
├── src/
│   └── main/
│       ├── java/
│       │   └── com/anwesha/student_management/
│       │       ├── Student.java
│       │       ├── HelloController.java
│       │       ├── GlobalExceptionHandler.java
│       │       ├── service/
│       │       │   └── StudentService.java
│       │       └── repository/
│       │           └── StudentRepository.java
│       └── resources/
├── pom.xml
└── README.md
```

## API Endpoints

| Method | Endpoint | Description |
|---|---|---|
| GET | `/students` | Get all students |
| GET | `/students/{id}` | Get student by ID |
| POST | `/students` | Add a student |
| PUT | `/students/{id}` | Update student details |
| DELETE | `/students/{id}` | Delete a student |

## Database Configuration

This project uses MySQL.

1. Create a database named `student_db`.
2. Configure your MySQL username and password in `application.properties`.
3. Use `application.properties.example` as a configuration reference.

**Note:** Do not upload your actual database password or credentials.

## Running the Project

1. Clone or download this repository.
2. Configure the MySQL database.
3. Open the project in your IDE.
4. Run the application using:

```powershell
.\mvnw.cmd spring-boot:run
```

The application runs at:

`http://localhost:8080`

## Learning Outcomes

Through this project, I explored:

- REST API development using Spring Boot
- Controller-Service-Repository architecture
- CRUD operations
- Database connectivity using Spring Data JPA
- Input validation and exception handling
- Testing APIs using PowerShell

## Project Status

Completed as a beginner-level learning project. Further improvements may be added as I continue exploring backend development.
