# Mortgage Loan Origination System (Mortgage LOS)

A RESTful backend application built with **Java, Spring Boot, Spring Data JPA, and MySQL** to manage mortgage loan applications. The application provides APIs to create, retrieve, and update loan application statuses, with request validation and centralized exception handling.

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
| Java 17 | Programming language and compilation target |
| Spring Boot | Application framework |
| Spring Web | REST API development |
| Spring Data JPA | Database access |
| Hibernate | ORM and entity mapping |
| MySQL | Relational database |
| Maven | Build and dependency management |
| Git and GitHub | Version control and source code hosting |

## Project Structure

```text
mortgage-los/
├── src/
│   └── main/
│       ├── java/
│       │   └── com/example/mortgage_los/
│       │       ├── MortgageLosApplication.java
│       │       ├── controller/
│       │       │   └── LoanController.java
│       │       ├── model/
│       │       │   └── Loan.java
│       │       ├── repository/
│       │       │   └── LoanRepository.java
│       │       └── exception/
│       │           ├── LoanNotFoundException.java
│       │           └── GlobalExceptionHandler.java
│       └── resources/
│           └── application.properties
├── .gitignore
├── mvnw
├── mvnw.cmd
├── pom.xml
└── README.md
```

## Prerequisites

Install or configure the following:

- JDK 17 or a compatible JDK for the project's configured Java release
- MySQL Server
- Visual Studio Code or another Java IDE
- Git

The project includes the Maven Wrapper, so a separate Maven installation is generally not required.

## Database Configuration

### 1. Create the database

Open MySQL and execute:

```sql
CREATE DATABASE mortgage_los;
```

### 2. Configure the database connection

Open `src/main/resources/application.properties` and configure the following properties. Preserve any other settings already present in your project.

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/mortgage_los
spring.datasource.username=root
spring.datasource.password=${DB_PASSWORD}

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
spring.jpa.database-platform=org.hibernate.dialect.MySQLDialect

server.port=8080
```

Replace `root` with your MySQL username if necessary.

**Security:** Keep your actual database password out of source code and GitHub. The `${DB_PASSWORD}` setting reads the password from an environment variable.

### 3. Set the database password on macOS

In the Terminal where you will start the application, run:

```bash
read -s "DB_PASSWORD?Enter your MySQL password: "
export DB_PASSWORD
echo
```

Enter your MySQL password when prompted. The password will not be displayed as you type.

## Build and Run the Application

Navigate to the project directory:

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

Wait until the Spring Boot application reports that it has started. Keep this Terminal open while testing the API.

The base URL is:

```text
http://localhost:8080
```

## REST API Endpoints

Base path: `/api/loans`

| Method | Endpoint | Description | Expected response |
|---|---|---|---|
| GET | `/api/loans` | Retrieve all loans | 200 OK |
| GET | `/api/loans/{id}` | Retrieve a loan by ID | 200 OK |
| POST | `/api/loans` | Create a loan | 201 Created |
| PATCH | `/api/loans/{id}/status` | Update a loan status | 200 OK |

### 1. Retrieve all loans

```bash
curl -i http://localhost:8080/api/loans
```

Example response:

```json
[
  {
    "id": 1,
    "applicantName": "Rahul Kumar",
    "borrowerName": null,
    "loanAmount": 250000.00,
    "interestRate": null,
    "termInYears": 30,
    "status": "APPROVED"
  }
]
```

The response contains the loans currently stored in your database. Your actual records may differ.

### 2. Retrieve a loan by ID

```bash
curl -i http://localhost:8080/api/loans/1
```

Replace `1` with an existing loan ID.

If the requested loan does not exist, the application returns HTTP `404 Not Found`.

Example error response:

```json
{
  "error": "Loan not found: 999"
}
```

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

The application assigns `PENDING` as the default status when no status is provided.

A successful request returns HTTP `201 Created` with the saved loan record.

### 4. Update a loan status

The supported statuses are:

- `PENDING`
- `APPROVED`
- `REJECTED`

Example:

```bash
curl -i -X PATCH http://localhost:8080/api/loans/1/status \
  -H "Content-Type: application/json" \
  -d '{
    "status": "APPROVED"
  }'
```

Replace `1` with the ID of the loan you want to update.

A successful request returns HTTP `200 OK` with the updated record.

## Validation and Error Handling

The application validates loan data before saving it.

For example, try submitting invalid data:

```bash
curl -i -X POST http://localhost:8080/api/loans \
  -H "Content-Type: application/json" \
  -d '{
    "applicantName": "",
    "loanAmount": -100,
    "termInYears": 0
  }'
```

Expected response: HTTP `400 Bad Request`.

Example validation errors:

```json
{
  "applicantName": "Applicant name is required",
  "loanAmount": "Loan amount must be greater than zero",
  "termInYears": "Loan term must be greater than zero"
}
```

The `GlobalExceptionHandler` centralizes handling for loan-not-found and request-validation exceptions.

## Testing

The following checks have been performed during development:

- Retrieve all loans with `GET /api/loans` — HTTP 200
- Submit invalid loan data — HTTP 400
- Retrieve a nonexistent loan — HTTP 404
- Update a loan status — HTTP 200
- Compile the project with `./mvnw clean compile` — BUILD SUCCESS

Run these checks again against your current application if you make changes.

## GitHub Repository

Source code: https://github.com/NPKollappaDev/mortgage-los

## Future Enhancements

Potential improvements for future versions include:

- Add service-layer separation between controllers and repositories
- Add automated unit and integration tests
- Add loan status transition rules and business validations
- Add pagination and search for loan applications
- Add authentication and role-based authorization
- Add API documentation with OpenAPI/Swagger
- Add Docker support for the application and database
- Add CI/CD using GitHub Actions

## Author

**NP KOLLAPPA**

Java Backend Development | Spring Boot | REST APIs | MySQL
