# FakeStore + Product CRUD API

A Spring Boot 3 REST backend featuring local Product CRUD with Spring Data JPA, validation, centralized exception handling, pagination, and read-only integration with the public FakeStore API.

## Tech stack
- Java 17, Spring Boot 3.5.7, Maven
- Spring Web, Spring Data JPA, Jakarta Bean Validation
- H2 file database (no separate database installation)
- JUnit 5 + MockMvc

## Run locally
1. Install JDK 17+ and Maven 3.9+.
2. From this directory run `mvn clean test`.
3. Start the application with `mvn spring-boot:run`.
4. Base URL: `http://localhost:8080`.
5. H2 console: `http://localhost:8080/h2-console` (JDBC URL: `jdbc:h2:file:./data/productdb`, user `sa`, blank password).

## Product CRUD endpoints
All local CRUD operations persist to the H2 database.

| Method | Endpoint | Description | Success |
|---|---|---|---|
| POST | `/api/products` | Create a product | 201 Created |
| GET | `/api/products` | Get paginated products | 200 OK |
| GET | `/api/products/{id}` | Get one product | 200 OK |
| PUT | `/api/products/{id}` | Replace/update a product | 200 OK |
| DELETE | `/api/products/{id}` | Delete a product | 204 No Content |

### Pagination and sorting
`GET /api/products?page=0&size=10&sortBy=id&direction=asc`
- `page` is zero-based; default `0`.
- `size` defaults to `10`, allowed range `1..100`.
- `sortBy` defaults to `id` (valid entity properties: `id`, `title`, `price`, `category`).
- `direction` accepts `asc` or `desc`.

## FakeStore API endpoints
These endpoints proxy live data from `https://fakestoreapi.com` and do not save it locally:
- `GET /api/fakestore/products`
- `GET /api/fakestore/products/{id}`

The public service requires internet access. A remote service failure is returned as a server error with a generic message.

## Example request body
```json
{
  "title": "Wireless Mouse",
  "price": 799.00,
  "description": "Ergonomic wireless mouse with adjustable DPI.",
  "category": "electronics",
  "image": "https://example.com/mouse.png"
}
```

## Validation and error responses
`ProductRequest` uses `@NotBlank`, `@NotNull`, `@DecimalMin`, `@Digits`, and `@Size`; controller create/update methods use `@Valid`.

Example validation response (HTTP 400):
```json
{
  "timestamp": "2026-12-29T12:00:00Z",
  "status": 400,
  "error": "Bad Request",
  "message": "Validation failed",
  "path": "/api/products",
  "validationErrors": { "title": "Title is required", "price": "Price must be greater than zero" }
}
```
Other statuses: 404 for missing product, 400 for malformed JSON or invalid pagination, 500 for unexpected server errors.

## Postman testing
Import `postman/FakeStore-Product-API.postman_collection.json` into Postman. Run the requests in order; the Create request saves the returned ID to the collection variable `productId`, which is used by Get By ID, Update and Delete.

## Project structure
```
src/main/java/com/example/productapi
  controller/       ProductController, FakeStoreController
  dto/              ProductRequest, ProductResponse
  entity/           Product
  exception/        ApiError, ResourceNotFoundException, GlobalExceptionHandler
  repository/       ProductRepository
  service/          ProductService, FakeStoreService
src/test/java/...   ProductControllerTest
postman/            Postman collection
```

## Publish to GitHub
Create an empty GitHub repository, then run from this project directory:
```bash
git init
git add .
git commit -m "Build Spring Boot FakeStore and Product CRUD API"
git branch -M main
git remote add origin https://github.com/<YOUR_USERNAME>/<YOUR_REPOSITORY>.git
git push -u origin main
```
Replace the placeholder with your GitHub username and repository name. Do not commit secrets or the generated `data/` database folder.
