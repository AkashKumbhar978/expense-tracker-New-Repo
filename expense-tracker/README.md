# Smart Expense Tracker API

A RESTful API built using Spring Boot to manage personal expenses.

## Technologies Used

- Java 17
- Spring Boot 4
- Maven
- JUnit 5
- Swagger/OpenAPI
- Postman

## Features

- Add Expense
- View All Expenses
- Filter Expenses by Category
- Calculate Total Expenses
- Calculate Total Expenses by Category
- Delete Expense

## Project Structure

src/
├── main/
│   ├── java/
│   └── resources/
└── test/

## How to Run

Clone the repository:

```bash
git clone <repository-url>
```

Move to the project folder:

```bash
cd expense-tracker
```

Run the application:

```bash
mvn spring-boot:run
```

Application runs on:

```
http://localhost:8080
```

## Swagger UI

```
http://localhost:8080/swagger-ui/index.html
```

## API Endpoints

| Method | Endpoint | Description |
|--------|----------|-------------|
| POST | /expenses | Add Expense |
| GET | /expenses | Get All Expenses |
| GET | /expenses?category=Food | Filter by Category |
| GET | /expenses/total | Get Total Expenses |
| GET | /expenses/total?category=Food | Total by Category |
| DELETE | /expenses/{id} | Delete Expense |

## Run Unit Tests

```bash
mvn test
```

All JUnit tests pass successfully.