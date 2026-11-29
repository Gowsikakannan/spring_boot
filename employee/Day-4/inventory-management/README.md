# Day-04: Inventory Management System

A REST API built using Java 21, Spring Boot, Spring Data JPA, and the H2 in-memory SQL database.

## Features
- Create a product
- List all products
- Retrieve a product by ID
- Update product details
- Update stock quantity
- Delete a product
- Validate required fields, non-negative quantity and price, and unique SKU

## Layers
`ProductController -> ProductService -> ProductRepository -> H2 Database`

## Run in IntelliJ IDEA
1. Extract/open this project folder in IntelliJ IDEA.
2. Wait for Maven dependencies to load.
3. Make sure Project SDK is Java 21.
4. Run `InventoryManagementApplication.java`.
5. The application starts at `http://localhost:8080`.

## API endpoints

| Method | Endpoint | Purpose |
|---|---|---|
| POST | `/api/products` | Add a product |
| GET | `/api/products` | Get all products |
| GET | `/api/products/{id}` | Get product by ID |
| PUT | `/api/products/{id}` | Update product |
| PATCH | `/api/products/{id}/stock` | Update stock quantity |
| DELETE | `/api/products/{id}` | Delete product |

## Test the API
Open `inventory-requests.http` in IntelliJ and click the green run icon beside each request.

You can open `http://localhost:8080/api/products` in a browser to view all products (initially an empty JSON array).

## H2 Console
Open `http://localhost:8080/h2-console` and use:

- JDBC URL: `jdbc:h2:mem:inventorydb`
- User Name: `sa`
- Password: leave blank

Example SQL:
```sql
SELECT * FROM PRODUCTS;
```

**Note:** H2 is an in-memory database. Its data is cleared when the application stops.
