# Mortgage Loan Origination System (Mortgage LOS)

A Java backend project built with Spring Boot, Spring Data JPA, and MySQL to manage mortgage loan applications. The project demonstrates REST API development, database integration, input validation, automated testing, and Git-based version control.

## Features

- Create and retrieve mortgage loan applications
- Retrieve a loan by ID
- Update loan status
- Pagination and sorting for loan records
- Search loans by borrower name
- Filter loans by status
- Combine borrower-name search and status filtering
- Calculate monthly EMI, total repayment, and total interest
- Validate EMI calculator inputs
- Handle missing loan records and invalid requests
- Persist loan data using MySQL and Spring Data JPA
- Document REST APIs with Swagger/OpenAPI

## Technology Stack

| Technology | Purpose |
|---|---|
| Java 17 language compatibility | Application development |
| Spring Boot 4.1.1 | Backend framework |
| Spring Web MVC | REST APIs |
| Spring Data JPA | Database access |
| Hibernate | Object-relational mapping |
| MySQL | Relational database |
| Maven | Build and dependency management |
| JUnit and Spring Boot Test | Automated testing |
| Mockito | Mocking dependencies in tests |
| Swagger/OpenAPI | API documentation |
| Git and GitHub | Version control |
| Visual Studio Code | Development environment |

## Project Structure

```text
mortgage-los/
├── src/
│   ├── main/
│   │   ├── java/com/example/mortgage_los/
│   │   │   ├── controller/
│   │   │   ├── model/
│   │   │   ├── repository/
│   │   │   ├── service/
│   │   │   └── exception/
│   │   └── resources/
│   │       └── application.properties
│   └── test/
│       └── java/com/example/mortgage_los/
├── pom.xml
├── .gitignore
└── README.md
```

## Prerequisites

- JDK 17 or a compatible JDK
- MySQL Server
- Maven
- Git
- Visual Studio Code or another Java IDE

## Database Configuration

Create the database using your MySQL client:

```sql
CREATE DATABASE mortgage_los;
```

The application uses this local database connection:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/mortgage_los
spring.datasource.username=root
spring.datasource.password=${DB_PASSWORD}
spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
spring.jpa.database-platform=org.hibernate.dialect.MySQLDialect
server.port=8080
```

Keep your actual database password outside source control. Never commit passwords or real borrower information to GitHub.

On macOS, set the password in the Terminal session where you will run the application or tests:

```bash
read -s "DB_PASSWORD?Enter your MySQL root password: "
export DB_PASSWORD
```

The password is hidden while you type. Do not put the password in this README or in a committed configuration file.

## Build and Test

Open Terminal and navigate to the project:

```bash
cd ~/Downloads/mortgage-los
```

Compile the application:

```bash
mvn clean compile
```

Run the automated tests:

```bash
mvn clean test
```

A successful Maven build ends with:

```text
BUILD SUCCESS
```

Database-backed tests may require MySQL to be running and `DB_PASSWORD` to be configured in the same Terminal session.

## Run the Application

After configuring MySQL and the password, run:

```bash
mvn spring-boot:run
```

The application listens on port 8080, according to the current configuration.

Base URL:

```text
http://localhost:8080
```

Keep the application running while testing endpoints. Use another Terminal window or Swagger UI to send requests.

## REST API Endpoints

### Loan APIs

Base path: `/api/loans`

| Method | Endpoint | Purpose |
|---|---|---|
| GET | `/api/loans` | Retrieve loan records |
| GET | `/api/loans/{id}` | Retrieve a loan by ID |
| POST | `/api/loans` | Create a loan |
| PATCH | `/api/loans/{id}/status` | Update loan status |

The loan-list API supports pagination, sorting, borrower-name search, and status filtering. Check the controller for the exact query parameter names and defaults.

### EMI Calculator API

| Method | Endpoint | Purpose |
|---|---|---|
| GET | `/api/emi/calculate` | Calculate EMI and repayment totals |

Example request:

```bash
curl -G "http://localhost:8080/api/emi/calculate" \
  --data-urlencode "principal=2000000" \
  --data-urlencode "annualInterestRate=7.5" \
  --data-urlencode "termInYears=20"
```

The response includes:

- `principal`
- `annualInterestRate`
- `termInYears`
- `monthlyEMI`
- `totalRepayment`
- `totalInterest`

The calculator validates the principal, annual interest rate, and loan term. The current controller accepts a positive principal, an interest rate from 0 to 100, and a term from 1 to 50 years.

## Swagger UI

With the application running, open:

http://localhost:8080/swagger-ui/index.html

Swagger UI lets you inspect the API operations and send test requests from your browser.

## Testing

The project includes automated service and controller tests, including EMI calculation and validation scenarios.

Run all tests:

```bash
mvn clean test
```

Also test the running application against MySQL before describing its database behavior as verified.

## GitHub Repository

[Mortgage LOS — GitHub](https://github.com/NPKollappaDev/mortgage-los)

## Future Enhancements

- Global, consistent API error response format
- Authentication and role-based authorization
- Additional loan workflow and status-transition rules
- More integration tests
- Docker support
- Continuous integration with GitHub Actions
- Deployment to a cloud platform

## Author

**NP KOLLAPPA**

Java Backend Development | Spring Boot | REST APIs | MySQL
