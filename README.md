# Employee CRUD Application

A REST API for managing employee records. The application uses Spring Boot, Spring Data JPA, and MySQL.

## Requirements

- Java 21
- MySQL

## Getting Started

1. Create the database:

   ```sql
   CREATE DATABASE employee_management;
   ```

2. Configure the MySQL connection in `src/main/resources/application.properties`. The current defaults use `localhost:3306`, database `employee_management`, and username/password `root`/`root`. Change these values to match your local MySQL setup. Do not use the sample credentials in production.

3. Start the application from the project root:

   ```powershell
   .\mvnw.cmd spring-boot:run
   ```

The API listens on `http://localhost:8080`.

## API

All endpoints use the `/api` base path and accept/return JSON where applicable.

| Method | Endpoint | Description | Success response |
| --- | --- | --- | --- |
| `POST` | `/api/employee` | Create an employee | `201 Created` with the employee |
| `GET` | `/api/employee/{id}` | Get an employee by ID | `200 OK` with the employee |
| `GET` | `/api/employee` | List employees | `200 OK` with an array |
| `PUT` | `/api/employee/{id}` | Update an employee | `201 Created` with the updated employee |
| `DELETE` | `/api/employee/{id}` | Delete an employee | `204 No Content` |

Create and update requests use this JSON shape:

```json
{
  "name": "Alex Morgan",
  "department": "Engineering",
  "salary": 85000.0
}
```

Employee responses include `id`, `name`, `department`, `salary`, and `createdAt`.

## Build and Test

```powershell
.\mvnw.cmd test
```

Create a runnable JAR with:

```powershell
.\mvnw.cmd package
```
