  # Product Order System

Spring Boot backend application for managing products, users, and orders with JWT authentication and role-based access control.

## Features

- User authentication with JWT
- Role-based authorization (USER, PREMIUM_USER, ADMIN)
- Product CRUD operations with search and filtering
- Order management with stock validation
- Dynamic discount calculation using Strategy pattern
- Soft delete for products
- Redis caching (optional, configurable)
- Database migrations with Flyway
- API documentation with Swagger
- Multiple environment profiles (dev, prod)

## Tech Stack

- Java 17
- Spring Boot 3.2.0
- Spring Security with JWT
- Spring Data JPA
- PostgreSQL / H2
- Redis (optional)
- Flyway
- JUnit 5 & Mockito
- Swagger/OpenAPI
- Docker

## Quick Start

### Development Environment

```bash
mvn spring-boot:run
```

This runs with H2 in-memory database and simple caching.

### Production Environment

```bash
export SPRING_PROFILE=prod
export DATABASE_URL=jdbc:postgresql://localhost:5432/productdb
export DATABASE_USERNAME=postgres
export DATABASE_PASSWORD=yourpassword
export CACHE_ENABLED=true
export REDIS_HOST=localhost
export REDIS_PORT=6379

mvn spring-boot:run
```

### Docker Deployment

```bash
docker-compose up -d
```

## Configuration

### Environment Profiles

- **dev**: H2 database, simple caching, detailed logging
- **prod**: PostgreSQL, optional Redis caching, minimal logging

### Environment Variables

| Variable | Description | Default |
|----------|-------------|---------|
| SPRING_PROFILE | Active profile (dev/prod) | dev |
| DATABASE_URL | Database JDBC URL | jdbc:h2:mem:testdb |
| DATABASE_USERNAME | Database username | sa |
| DATABASE_PASSWORD | Database password | |
| CACHE_ENABLED | Enable Redis caching | false |
| REDIS_HOST | Redis host | localhost |
| REDIS_PORT | Redis port | 6379 |
| JWT_SECRET | JWT signing secret | (default provided) |

## API Endpoints

### Authentication
- `POST /api/auth/register` - Register new user
- `POST /api/auth/login` - Login and get JWT token

### Products
- `GET /api/products` - Get all products (paginated)
- `GET /api/products/{id}` - Get product by ID
- `GET /api/products/search` - Search products
- `POST /api/products` - Create product (Admin only)
- `PUT /api/products/{id}` - Update product (Admin only)
- `DELETE /api/products/{id}` - Delete product (Admin only)

### Orders
- `POST /api/orders` - Place order
- `GET /api/orders/{id}` - Get order details
- `GET /api/orders/my-orders` - Get user's orders
- `GET /api/orders` - Get all orders (Admin only)

## Testing

```bash
mvn test
```

Controller tests are included for all endpoints with proper security mocking.

## Discount Rules

- USER: No discount
- PREMIUM_USER: 10% discount
- Orders > $500: Additional 5% discount
- Discounts are cumulative

## Default Test Accounts

| Username | Password | Role |
|----------|----------|------|
| admin | admin123 | ADMIN |
| user1 | admin123 | USER |
| premium1 | admin123 | PREMIUM_USER |

## API Documentation

Access Swagger UI: http://localhost:8080/swagger-ui.html

## Building

```bash
mvn clean package
```

## Running Tests

```bash
mvn clean test
```

## Database Migrations

Flyway migrations are located in `src/main/resources/db/migration/`

Migrations run automatically on application startup.

## Project Structure

```
src/main/java/com/tcs/productorder/
├── config/           - Configuration classes
├── controller/       - REST controllers
├── dto/              - Data Transfer Objects (Records)
├── entity/           - JPA entities
├── exception/        - Exception handling
├── repository/       - Data access layer
├── security/         - Security configuration and JWT
├── service/          - Business logic
└── strategy/         - Discount calculation strategies
```

## License

MIT
