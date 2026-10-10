# Mortgage Loan Origination System (LOS)

A Java Spring Boot backend project for managing the mortgage loan origination process, from loan application submission to application tracking.

## Project Overview

The **Mortgage Loan Origination System (LOS)** is a backend application designed to support the management of mortgage loan applications. The project focuses on building REST APIs, integrating a MySQL database, and applying Java backend development practices.

This project is being developed as a practical portfolio project to demonstrate Java, Spring Boot, database integration, and REST API development skills.

## Technology Stack

- **Programming Language:** Java
- **Backend Framework:** Spring Boot
- **Database:** MySQL
- **ORM:** Spring Data JPA / Hibernate
- **Build Tool:** Maven
- **Version Control:** Git and GitHub
- **Development Environment:** Visual Studio Code

## Key Features

Planned features for the project include:

- Create and manage mortgage loan applications
- Retrieve loan application details
- Update application information
- Track loan application status
- Store application data in MySQL
- Expose RESTful APIs for application management
- Handle errors and validate incoming requests

*Feature availability depends on the current implementation.*

## Project Structure

```text
mortgage-los/
├── .mvn/
│   └── wrapper/
├── src/
│   ├── main/
│   │   ├── java/
│   │   └── resources/
│   └── test/
├── .gitignore
├── mvnw
├── mvnw.cmd
└── pom.xml
```

## Prerequisites

Install the following before running the application:

- Java Development Kit (JDK) compatible with the project configuration
- MySQL Server
- Visual Studio Code or another Java IDE
- Git

Check Java and Git:

```bash
java -version
git --version
```

## Database Setup

1. Start your MySQL server.
2. Connect to MySQL.
3. Create the project database:

```sql
CREATE DATABASE mortgage_los;
```

Configure your database connection in `src/main/resources/application.properties`:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/mortgage_los
spring.datasource.username=root
spring.datasource.password=${DB_PASSWORD}

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true

server.port=8080
```

Set the database password as an environment variable in your terminal:

```bash
export DB_PASSWORD='your_mysql_password'
```

Replace the example value with your actual MySQL password. Do not commit real passwords, credentials, or secrets to GitHub.

## Run the Application

Clone the repository:

```bash
git clone https://github.com/NPKollappaDev/mortgage-los.git
cd mortgage-los
```

Run the application using the Maven wrapper:

```bash
./mvnw spring-boot:run
```

On Windows, use:

```bat
mvnw.cmd spring-boot:run
```

When the application starts successfully, it will use port `8080`, unless configured otherwise.

Application URL:

http://localhost:8080

Note: Opening the root URL in a browser may return a 404 response until a controller or endpoint is mapped to `/`.

## API Development Roadmap

The following REST API operations are planned for development:

| Method | Example Endpoint | Purpose |
|---|---|---|
| POST | `/api/loans` | Create a loan application |
| GET | `/api/loans` | Retrieve all applications |
| GET | `/api/loans/{id}` | Retrieve an application by ID |
| PUT | `/api/loans/{id}` | Update an application |
| DELETE | `/api/loans/{id}` | Delete an application |

These are proposed endpoints and should be considered implemented only after they have been added and tested in the application.

## Learning Objectives

This project provides practical experience with:

- Core Java and object-oriented programming
- Spring Boot application development
- REST API design
- MySQL database connectivity
- JPA and Hibernate
- Maven project management
- Git and GitHub workflows
- Backend application debugging

## Future Enhancements

- Input validation and global exception handling
- Loan eligibility checks
- Loan approval workflow
- Spring Security and JWT authentication
- Unit and integration testing
- API documentation with Swagger/OpenAPI
- Docker-based deployment
- Cloud deployment

## Current Status

**In development.** Features and API endpoints will be documented as they are implemented and tested.

## Author

**NP KOLLAPPA**

GitHub: https://github.com/NPKollappaDev

---

*This project is intended for educational and portfolio purposes and is not a production-ready mortgage lending system.*
