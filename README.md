# Mortgage Loan Origination System (Mortgage LOS)

A Java backend application built with Spring Boot, Spring Data JPA, and MySQL to manage mortgage loan applications. This project demonstrates REST API development, database integration, input validation, exception handling, automated testing, and Git-based version control.

## Features

- Create mortgage loan applications
- Retrieve all loans or retrieve a loan by ID
- Update loan application status
- Paginate and sort loan records
- Search by borrower name
- Filter loan records by status
- Combine borrower-name search and status filtering
- Calculate monthly EMI, total repayment, and total interest
- Validate loan and EMI calculator inputs
- Return JSON error responses for supported exception types
- Persist loan data using MySQL and Spring Data JPA
- Explore REST APIs through Swagger UI

## Technology Stack

| Technology | Purpose |
|---|---|
| Java 17 language compatibility | Application development |
| Spring Boot 4.1.1 | Backend framework |
| Spring Web MVC | REST API development |
| Spring Data JPA | Database access |
| Hibernate | Object-relational mapping |
| MySQL 8.4 | Relational database |
| Maven 3.10.0 | Build and dependency management |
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
- Maven 3.10.0 or a compatible version
- Git
- Visual Studio Code or another Java IDE

## Database Configuration

Create the database in MySQL:

```sql
CREATE DATABASE mortgage_los;
```

Configure `src/main/resources/application.properties`:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/mortgage_los
spring.datasource.username=root
spring.datasource.password=${DB_PASSWORD}
spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
spring.jpa.database-platform=org.hibernate.dialect.MySQLDialect
server.port=8080
```

Keep database credentials outside source control. Never commit passwords, secret files, database dumps, or real borrower information.

### Configure the database password on macOS

In the Terminal session where you will run the application or tests, enter:

```bash
read -s "DB_PASSWORD?Enter your MySQL root password: "
export DB_PASSWORD
echo
```

Enter your password at the prompt. The password will not appear on screen.

The environment variable must be set in the same Terminal session used to run Maven.

## Build and Test

Navigate to your project directory:

```bash
cd ~/Downloads/mortgage-los
```

Compile the project:

```bash
./mvnw clean compile
```

Run the automated tests:

```bash
./mvnw clean test
```

A successful build ends with:

```text
BUILD SUCCESS
```

Database-backed tests require MySQL to be running and `DB_PASSWORD` to be configured when required by the test configuration.

## Run the Application

After configuring MySQL and the database password, start the application:

```bash
./mvnw spring-boot:run
```

The application listens on port `8080`.

Base URL: http://localhost:8080

Keep the application running while testing APIs from another Terminal window or Swagger UI.

## Run with Docker

### Prerequisites

- Docker Desktop installed and running.
- Docker Compose available through `docker compose`.

### Start the application

The project includes a `Dockerfile`, `compose.yaml`, and a Docker-specific Spring configuration.

1. Create a local `.env` file in the project root. Keep credentials private and do not commit this file to GitHub.

   Required variables:
   - `DB_NAME`
   - `DB_USER`
   - `DB_PASSWORD`
   - `MYSQL_ROOT_PASSWORD`

2. Build and start the application and MySQL database:

   ```bash
   docker compose up --build -d
   ```

3. Check container status:

   ```bash
   docker compose ps
   ```

4. View application logs:

   ```bash
   docker compose logs app
   ```

5. Open [Swagger UI](http://localhost:8080/swagger-ui/index.html).

Loan API base path: `/api/loans`

### Stop the application

```bash
docker compose down
```

MySQL data persists in a named Docker volume when containers are stopped or removed. To delete the volume and its data, run `docker compose down -v`. This deletion is destructive.

Keep `.env` and all credentials out of source control. Use synthetic data for development and demonstrations.

## Production Deployment

The application is deployed on Render, with a React frontend and a Spring Boot backend.

- **Frontend:** https://mortgage-los-frontend.onrender.com
- **Backend base URL:** https://mortgage-los.onrender.com
- **Loan API:** https://mortgage-los.onrender.com/api/loans
- **Swagger UI:** https://mortgage-los.onrender.com/swagger-ui/index.html
- **OpenAPI specification:** https://mortgage-los.onrender.com/v3/api-docs

The production loan-list endpoint has been verified to return HTTP 200 with paginated JSON data. The frontend has been verified to connect to the backend and display loan records. Loan creation, status updates, persistence after refresh, search, status filters, and the EMI calculation API have also been tested successfully.

**Note:** Opening the production base URL may display a Spring Boot Whitelabel 404 page because no homepage is mapped to `/`. Use the Loan API endpoint or Swagger UI to interact with the application.

### Example production requests

Retrieve all loans:

```bash
curl -i https://mortgage-los.onrender.com/api/loans
```

Retrieve a loan by ID:

```bash
curl -i https://mortgage-los.onrender.com/api/loans/60001
```

These examples use synthetic development data. Replace the loan ID with an existing record when testing.

## REST API Endpoints

### Loan APIs

Base path: `/api/loans`

| Method | Endpoint | Purpose |
|---|---|---|
| GET | `/api/loans` | Retrieve loan records |
| GET | `/api/loans/{id}` | Retrieve a loan by ID |
| POST | `/api/loans` | Create a loan |
| PATCH | `/api/loans/{id}/status` | Update loan status |

The loan-list endpoint supports pagination, sorting, borrower-name search, and status filtering. Refer to the controller for supported query parameters, defaults, and allowed values.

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

The calculator validates its inputs. The current implementation accepts a positive principal, an annual interest rate from 0 to 100, and a term from 1 to 50 years.

### Error Handling

The application includes centralized exception handling for:

- Loan records that cannot be found
- Bean Validation failures
- Invalid requests raised through `ResponseStatusException`

For example, an invalid EMI request with a principal of zero returns HTTP `400 Bad Request` with a JSON error message.

## Swagger UI

With the application running locally, open:

http://localhost:8080/swagger-ui/index.html

For the deployed backend, open:

https://mortgage-los.onrender.com/swagger-ui/index.html

Use Swagger UI to inspect API operations and send test requests.

## Testing

Run the full test suite with:

```bash
./mvnw clean test
```

The project includes tests for service behavior, exception handling, and application startup. The latest test run reported by the developer was successful (`BUILD SUCCESS`). Run the test command above again to verify the current version.

## Future Enhancements

- Authentication and role-based authorization
- More comprehensive loan workflow and status-transition rules
- Additional API integration tests
- Continuous integration with GitHub Actions
- Production monitoring and deployment automation

## GitHub Repository

https://github.com/NPKollappaDev/mortgage-los

## Author

**NP KOLLAPPA**

Java Backend Development | Spring Boot | REST APIs | MySQL