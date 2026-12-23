# E-Commerce-Microservices

A Microservices-Based E-Commerce Backend built with Java and Spring Boot, featuring RESTful APIs, pagination, Redis caching, product and order management, authentication and authorization, and payment service integration. Designed for scalability, performance, and maintainability.

## Features

### 1. Product Management
- Manages product information using the Product model.
- Supports product CRUD operations.
- Organizes products using the Category model.
- Implements pagination for efficient data retrieval.
- Uses Redis caching to improve application performance.

### 2. Authentication and Authorization
- **User Registration:** Allows new users to register using their name, email, and password.
- **User Login:** Authenticates users using their email and password.
- **Password Encryption:** Uses BCrypt password hashing for secure password storage.
- **JWT Authentication:** Generates and validates JWT access tokens.
- **Token Validation:** Provides an API to validate access tokens.
- **OAuth 2.0 Integration:** Supports authentication and authorization through a separate Authentication and Authorization Service.
- **Role Management:** Allows creation and management of user roles.
- **Role-Based Authorization:** Restricts access to protected APIs based on assigned user roles.
- **User Identity Management:** Uses the authenticated user's identity to access user-specific resources.
- **Address Management:** Allows authenticated users to manage their delivery addresses.
- **Multiple Addresses:** Supports adding and retrieving multiple addresses for a user.
- **Default Address:** Allows users to set a default delivery address.

### 3. User Address Management
- Create a new delivery address.
- Retrieve all addresses belonging to the authenticated user.
- Retrieve a particular address using its ID.
- Update an existing address.
- Delete an address.
- Set or change the default delivery address.
- Ensures users can manage only their own addresses through authenticated identity.

### 4. Product Service Security
- Spring Security integration.
- JWT access token validation.
- OAuth 2.0 Resource Server configuration.
- Issuer URI configuration.
- Role-based endpoint protection.

### 5. Database Integration
- MySQL database integration.
- Spring Data JPA and Hibernate for database operations.
- Entity-based data persistence.

## Tech Stack

| Technology | Purpose |
|---|---|
| Java | Backend development |
| Spring Boot | Application development |
| Spring MVC | Application architecture |
| Spring Security | Authentication and authorization |
| OAuth 2.0 | Authorization framework integration |
| JWT | Access token authentication |
| BCrypt | Password hashing |
| Spring Data JPA | Database access |
| Hibernate | Object-relational mapping |
| MySQL | Relational database |
| Redis | Caching |
| Maven | Dependency management |
| Git & GitHub | Version control |

## Architecture

The application follows a Microservices Architecture in which different services handle independent business responsibilities.

### Product Service

Responsible for product and category management.

- Controller Layer: Handles incoming HTTP requests and API responses.
- Service Layer: Contains business logic for products and categories.
- Repository Layer: Performs database operations using Spring Data JPA.
- Model Layer: Defines product and category entities.
- Security Layer: Validates JWT access tokens and enforces access-control rules.
- Cache Layer: Uses Redis to cache frequently accessed product data.

### Authentication Service

Responsible for user authentication, authorization, role management, and address management.

- Controller Layer: Exposes authentication, role, and address management APIs.
- Service Layer: Handles registration, login, token validation, role creation, and address operations.
- Repository Layer: Performs database operations using Spring Data JPA.
- Model Layer: Defines user, role, and address entities.
- Security Layer: Handles authentication, password hashing, and access control.
- DTO Layer: Handles request and response data transfer.

## Authentication and Authorization Flow

1. The client sends registration details to the Authentication Service.
2. The Authentication Service creates a new user account and securely stores the encrypted password.
3. The client sends login credentials to the Authentication Service.
4. After successful authentication, the client receives a JWT access token.
5. The client sends the token in the `Authorization` header when accessing protected Product Service APIs.
6. Spring Security validates the JWT using the configured `issuer-uri`.
7. Spring Security applies role-based authorization to determine whether the request is permitted.
8. If the token is valid and the user has the required permissions, the request proceeds to the appropriate controller.

**Note:** The Product Service acts as an OAuth 2.0 Resource Server when configured to validate JWT access tokens issued by the Authentication Service.

## Authentication Service APIs

**Base URL:** `http://localhost:9000`

### Authentication APIs

| HTTP Method | Endpoint | Description |
|---|---|---|
| POST | `/auth/signup` | Register a new user |
| POST | `/auth/login` | Authenticate user |
| POST | `/auth/validate` | Validate JWT token |

### Role Management APIs

| HTTP Method | Endpoint | Description |
|---|---|---|
| POST | `/role/add` | Create a new role |

### User Address Management APIs

| HTTP Method | Endpoint | Description |
|---|---|---|
| POST | `/users/addresses/CreateAddress` | Add a new delivery address |
| GET | `/users/addresses/getAddresses` | Retrieve all user addresses |
| GET | `/users/addresses/getAddressById/{addressId}` | Retrieve address by ID |
| PUT | `/users/addresses/{addressId}` | Update an address |
| DELETE | `/users/addresses/{addressId}` | Delete an address |
| PATCH | `/users/addresses/{addressId}/default` | Set default address |

**Security:** Address management endpoints use the authenticated user's identity to identify the owner of the requested addresses.

## Database

The application uses **MySQL** as its relational database and **Spring Data JPA with Hibernate** to manage persistence.

Redis is used for caching frequently accessed product information.

### Core Domain Models

**Product Service**
- Product: Represents product information.
- Category: Represents product categories.

**Authentication Service**
- User: Stores registered user information.
- Roles: Defines user roles and authorization levels.
- Address: Stores delivery addresses associated with users.

## Environment Configuration

The application uses environment variables to manage database credentials and sensitive configuration.

Example configuration:

```properties
spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true

spring.datasource.url=${DATABASE_URL}
spring.datasource.username=${DATABASE_USERNAME}
spring.datasource.password=${DATABASE_PASSWORD}

server.port=9000
```

Configure the required environment variables before running the services.

Never commit database credentials, API keys, or JWT signing secrets to GitHub.

## Author

Developed as a backend engineering project to practice:

- Java and Spring Boot.
- Microservices Architecture.
- REST API Development.
- Spring Security and OAuth 2.0.
- JWT Authentication and Role-Based Authorization.
- MySQL and Database Design.
- Redis Caching.
- Inter-service Communication.

