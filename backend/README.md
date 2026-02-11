# Item API (Java + Spring Boot)

This is a simple Java backend application that exposes a RESTful API to manage items in memory.

## Features

- Java 17 + Spring Boot 3
- In-memory data store using `ConcurrentHashMap`
- REST endpoints to:
  - Add a new item
  - Get an item by ID
- Request validation with descriptive error responses
- Unit/integration tests using MockMvc

## Item Model

Each item includes:

- `id` (auto-generated)
- `name` (required, max 100 chars)
- `description` (required, max 500 chars)
- `price` (required, > 0)
- `category` (required, max 80 chars)

## API Endpoints

Base URL (local): `http://localhost:8080`

### 1) Add a new item

- **Method:** `POST`
- **Path:** `/api/items`
- **Request Body:**

```json
{
  "name": "Wireless Mouse",
  "description": "Ergonomic bluetooth mouse",
  "price": 29.99,
  "category": "Electronics"
}
```

- **Success Response:** `201 Created`

### 2) Get single item by ID

- **Method:** `GET`
- **Path:** `/api/items/{id}`
- **Success Response:** `200 OK`
- **Error Response:** `404 Not Found` if ID does not exist

## Input Validation

When a required field is missing or invalid, the API returns:

- **Status:** `400 Bad Request`
- **Body:** includes `fieldErrors` with field-level messages.

## How to Run

From the repository root:

```bash
cd backend
mvn spring-boot:run
```

Or run tests:

```bash
cd backend
mvn test
```

## Hosting / Demo

This backend can be hosted on services like Render, Railway, or Fly.io.

### Quick Render deployment steps

1. Push this repository to GitHub.
2. In Render, create a new **Web Service** from your repo.
3. Set:
   - **Root Directory:** `backend`
   - **Build Command:** `mvn clean package`
   - **Start Command:** `java -jar target/item-api-0.0.1-SNAPSHOT.jar`
4. Deploy and use the generated URL as your public demo endpoint.

> Note: Static hosts like Vercel/Netlify are primarily for frontend/static apps. For a Java backend, use a backend-capable host such as Render/Railway.
