# Mortgage Loan Origination System (Mortgage LOS)

A Java backend application built with Spring Boot, Spring Data JPA, and MySQL to manage mortgage loan applications. This project demonstrates REST API development, database integration, input validation, automated testing, and Git-based version control.

## Features

- Create mortgage loan applications
- Retrieve all loans or a loan by ID
- Update loan application status
- Paginate and sort loan records
- Search by borrower name
- Filter by loan status
- Combine borrower-name search and status filtering
- Calculate monthly EMI, total repayment, and total interest
- Validate loan and EMI calculator inputs
- Handle missing records and invalid requests
- Persist loan data using MySQL and Spring Data JPA
- Explore REST APIs through Swagger/OpenAPI

## Technology Stack

| Technology | Purpose |
|---|---|
| Java 17 language compatibility | Application development |
| Spring Boot 4.1.1 | Backend framework |
| Spring Web MVC | REST API development |
| Spring Data JPA | Database access |
| Hibernate | Object-relational mapping |
| MySQL 8.4 | Relational database |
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

- JDK 17 or a compatible newer JDK
- MySQL Server
- Maven 3.10 or compatible version
- Git
- Visual Studio Code or another Java IDE

## Database Configuration

Create the database in MySQL:

```sql
CREATE DATABASE mortgage_los;
```

Configure the application to use the local database:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/mortgage_los
spring.datasource.username=root
spring.datasource.password=${DB_PASSWORD}
spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
spring.jpa.database-platform=org.hibernate.dialect.MySQLDialect
server.port=8080
```

Keep database credentials outside source control. Never commit passwords, `.env` files containing secrets, database dumps, or real borrower information.

### Configure the database password on macOS

In the Terminal session where you will run the application or tests:

```bash
read -s "DB_PASSWORD?Enter your MySQL root password: "
export DB_PASSWORD
echo
```

Enter your password when prompted. It will not appear on screen.

## Build and Test

Navigate to the project directory:

```bash
cd ~/Downloads/mortgage-los
```

Compile the project:

```bash
mvn clean compile
```

Run the automated tests:

```bash
mvn clean test
```

A successful build ends with:

```text
BUILD SUCCESS
```

**Verified test result:** 14 tests run, 0 failures, 0 errors, and 0 skipped in the latest reported run.

Database-backed tests require MySQL to be running and `DB_PASSWORD` to be configured in the same Terminal session.

## Run the Application

After configuring MySQL and the password, start the application:

```bash
mvn spring-boot:run
```

If Maven is not on your PATH on macOS, use the Maven installation configured on your machine:

```bash
$HOME/tools/apache-maven-3.10.0/bin/mvn spring-boot:run
```

The application is configured to listen on port `8080`.

Base URL: `http://localhost:8080`

Keep the application running while testing APIs from another Terminal window or Swagger UI.

## REST API Endpoints

### Loan APIs

Base path: `/api/loans`

| Method | Endpoint | Purpose |
|---|---|---|
| GET | `/api/loans` | Retrieve loan records |
| GET | `/api/loans/{id}` | Retrieve a loan by ID |
| POST | `/api/loans` | Create a loan |
| PATCH | `/api/loans/{id}/status` | Update loan status |

The loan-list endpoint supports pagination, sorting, borrower-name search, and status filtering. Refer to the controller for the exact query parameter names and defaults.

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

The calculator validates its inputs. Based on the current implementation, the annual interest rate is limited to 0–100 and the term to 1–50 years.

## Swagger UI

With the application running, open:

[Swagger UI](http://localhost:8080/swagger-ui/index.html)

Use Swagger UI to inspect API operations and send test requests from your browser.

## Testing

The project includes controller, service, and application-context tests, including EMI calculation and loan-service scenarios.

Run all tests:

```bash
mvn clean test
```

Test the running application against MySQL separately when verifying database behavior.

## Future Enhancements

- Consistent global API error responses
- Authentication and role-based authorization
- Loan workflow and status-transition rules
- Additional integration tests
- Docker support
- Continuous integration with GitHub Actions
- Cloud deployment

## GitHub Repository

[Mortgage LOS — GitHub](https://github.com/NPKollappaDev/mortgage-los)

## Author

**NP KOLLAPPA**

Java Backend Development | Spring Boot | REST APIs | MySQL