# Mortgage Loan Origination System (Mortgage LOS)

A RESTful backend application built with **Java, Spring Boot, Spring Data JPA, and MySQL** to manage mortgage loan applications. The application provides APIs to create, retrieve, and update loan application statuses, with request validation and centralized exception handling.

## Project Overview

The Mortgage Loan Origination System (LOS) is a backend application designed to manage mortgage loan applications, from submission to status tracking.

This project demonstrates Java backend development, REST API design, relational database integration, and Maven-based build management.

## Features

- Create mortgage loan applications
- Retrieve all loan applications
- Retrieve a loan application by ID
- Update a loan application's status
- Validate applicant names, loan amounts, and loan terms
- Handle missing loan records with HTTP 404 responses
- Return validation errors with HTTP 400 responses
- Persist loan information in MySQL
- Manage database operations using Spring Data JPA

## Technology Stack

| Technology | Purpose |
|---|---|
| Java | Programming language |
| Spring Boot | Backend application framework |
| Spring Web | REST API development |
| Spring Data JPA | Database access |
| Hibernate | Object-relational mapping |
| MySQL | Relational database |
| Maven | Build and dependency management |
| Git and GitHub | Version control and source code hosting |
| Visual Studio Code | Development environment |

## Project Structure

```text
mortgage-los/
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com/example/mortgage_los/
│   │   │       ├── MortgageLosApplication.java
│   │   │       ├── controller/
│   │   │       │   └── LoanController.java
│   │   │       ├── model/
│   │   │       │   └── Loan.java
│   │   │       ├── repository/
│   │   │       │   └── LoanRepository.java
│   │   │       └── exception/
│   │   │           ├── LoanNotFoundException.java
│   │   │           └── GlobalExceptionHandler.java
│   │   └── resources/
│   │       └── application.properties
│   └── test/
├── .gitignore
├── mvnw
├── pom.xml
└── README.md
```

*Note: Adjust the package names and file tree to match the actual files in your repository.*

## Prerequisites

Install or configure:

- JDK compatible with the Java version specified in `pom.xml`
- MySQL Server
- Visual Studio Code or another Java IDE
- Git

The project includes the Maven Wrapper (`mvnw`), so a separate Maven installation is generally not required.

## Database Configuration

### 1. Create the database

Open your MySQL client and execute:

```sql
CREATE DATABASE mortgage_los;
```

### 2. Configure the database connection

Open `src/main/resources/application.properties`. Configure the relevant properties while preserving other settings already in your project.

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/mortgage_los
spring.datasource.username=${DB_USERNAME:root}
spring.datasource.password=${DB_PASSWORD}

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true

server.port=8080
```

These settings assume a local MySQL server and a compatible MySQL JDBC driver.

**Security:** Do not commit database passwords, production credentials, or sensitive borrower data to GitHub.

### 3. Configure environment variables on macOS

In the Terminal where you will run the application, execute:

```bash
export DB_USERNAME=root
read -s "DB_PASSWORD?Enter your MySQL password: "
export DB_PASSWORD
echo
```

Enter your actual MySQL password when prompted. It will not appear on the screen.

If your MySQL username is different, replace `root` with your configured username.

## Build and Run the Application

Navigate to your project directory. If your project is inside Downloads:

```bash
cd ~/Downloads/mortgage-los
```

Compile the project:

```bash
./mvnw clean compile
```

Run the application:

```bash
./mvnw spring-boot:run
```

Keep the Terminal open while testing the API. The examples below assume the application uses port `8080`.

Base URL:

`http://localhost:8080`

## REST API Endpoints

Base path: `/api/loans`

| Method | Endpoint | Description |
|---|---|---|
| GET | `/api/loans` | Retrieve all loans |
| GET | `/api/loans/{id}` | Retrieve a loan by ID |
| POST | `/api/loans` | Create a loan |
| PATCH | `/api/loans/{id}/status` | Update a loan status |

Confirm the endpoint paths and response codes against your implementation before publishing them as verified behavior.

### 1. Retrieve all loans

```bash
curl -i http://localhost:8080/api/loans
```

The response should contain the loan records currently stored in your database.

### 2. Retrieve a loan by ID

```bash
curl -i http://localhost:8080/api/loans/1
```

Replace `1` with an existing loan ID.

If your application implements the documented exception handling, a nonexistent ID should return HTTP `404 Not Found`.

### 3. Create a loan

```bash
curl -i -X POST http://localhost:8080/api/loans \
  -H "Content-Type: application/json" \
  -d '{
    "applicantName": "Priya Sharma",
    "loanAmount": 350000.00,
    "termInYears": 25
  }'
```

This example assumes the API accepts `applicantName`, `loanAmount`, and `termInYears`. Include a `status` field if your implementation requires it.

If your controller returns `201 Created`, a successful request should return that status and the created loan record.

### 4. Update a loan status

Example request:

```bash
curl -i -X PATCH http://localhost:8080/api/loans/1/status \
  -H "Content-Type: application/json" \
  -d '{
    "status": "APPROVED"
  }'
```

Replace `1` with the loan ID you want to update.

The example assumes the API accepts `PENDING`, `APPROVED`, and `REJECTED` as valid statuses. Verify these values against your code.

## Validation and Error Handling

The application can validate loan requests before saving them, depending on the validation rules implemented in the project.

Example invalid request:

```bash
curl -i -X POST http://localhost:8080/api/loans \
  -H "Content-Type: application/json" \
  -d '{
    "applicantName": "",
    "loanAmount": -100,
    "termInYears": 0
  }'
```

If request validation is configured, invalid data should return HTTP `400 Bad Request`.

If `GlobalExceptionHandler` is implemented, it can centralize error responses for validation failures and missing loan records.

## Testing

Run the project compilation check:

```bash
./mvnw clean compile
```

Run the automated tests:

```bash
./mvnw test
```

Manually test the GET, POST, and PATCH endpoints using `curl`.

Record test results only after running the relevant commands and requests successfully.

## GitHub Repository

Source code: [Mortgage LOS on GitHub](https://github.com/NPKollappaDev/mortgage-los)

## Future Enhancements

- Add automated unit and integration tests
- Introduce a service layer if not already implemented
- Add pagination and loan search
- Implement loan status transition rules
- Add authentication and role-based authorization
- Document APIs with OpenAPI/Swagger
- Add Docker support
- Configure CI/CD with GitHub Actions

## Author

**NP KOLLAPPA**

Java Backend Development | Spring Boot | REST APIs | MySQL