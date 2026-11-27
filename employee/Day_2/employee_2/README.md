# Day 02 - Spring Boot SQL Integration

Employee Management REST API using Java 21, Spring Boot, Spring Data JPA and H2.

## Run
1. Open this folder (`employee_2`) in IntelliJ IDEA.
2. Ensure Project SDK is Java 21.
3. Reload Maven dependencies.
4. Run `Employee2Application`.

## Endpoints
- `POST /api/employees` - create an employee
- `GET /api/employees` - list employees
- `GET /api/employees/{id}` - get one employee
- `PUT /api/employees/{id}` - update an employee
- `DELETE /api/employees/{id}` - delete an employee

Example JSON:
```json
{
  "name": "Anu",
  "email": "anu@example.com",
  "department": "IT",
  "salary": 45000
}
```

H2 console: http://localhost:8080/h2-console
JDBC URL: `jdbc:h2:mem:employeedb`
Username: `sa`
Password: (leave blank)

Note: H2 is an in-memory database. Data is cleared when the application stops.
