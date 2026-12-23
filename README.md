# E-Commerce Microservices

A **Microservices-Based E-Commerce Backend** built using Java and Spring Boot. The application follows a distributed architecture with independent services for product management, authentication, order management, and payment processing.

The project focuses on scalability, security, maintainability, REST API design, and communication between microservices.

## Architecture

The application consists of the following microservices:

```text
                   Client / Frontend
                          |
          +---------------+----------------+
          |               |                |
          v               v                v
    Authentication    Product Service   Order Service
       Service             |                |
          |                |                |
          |                |                v
          |                |           Payment Service
          |                |                |
          v                v                v
        MySQL             MySQL          Razorpay
          |
       User Data
```

Each service is independently developed and responsible for a specific business domain.

## Microservices

### 1. Product Service

**Port:** `9090`

Responsible for managing products and product categories.

**Features:**
- Product creation and management.
- Product retrieval.
- Product update and deletion.
- Category management.
- Pagination for retrieving product data.
- Spring Data JPA and Hibernate integration.
- MySQL database integration.
- Redis caching for frequently accessed product data.
- Spring Security integration.
- JWT-based authentication.
- Role-based authorization.

**Architecture:**

Follows the Spring MVC architecture:

- Controller Layer
- Service Layer
- Repository Layer
- Entity and DTO Layer

### 2. Authentication Service

**Port:** `9000`

Responsible for user authentication, authorization, and address management.

**Features:**
- User registration and login.
- Password hashing using BCrypt.
- OAuth2 and JWT-based authentication.
- JWT token generation and validation.
- Role-based access control.
- User and role management.
- Secure communication with resource services.
- User delivery address management.
- Support for multiple delivery addresses.
- Default delivery address management.

**Authentication APIs:**

| Method | Endpoint | Description |
|---|---|---|
| POST | `/auth/signup` | Register a new user |
| POST | `/auth/login` | Authenticate user |
| POST | `/auth/validate` | Validate authentication token |
| POST | `/role/add` | Add a role |

**Address Management APIs:**

| Method | Endpoint | Description |
|---|---|---|
| POST | `/users/addresses/CreateAddress` | Create delivery address |
| GET | `/users/addresses/getAddresses` | Retrieve user addresses |
| GET | `/users/addresses/getAddressById/{addressId}` | Retrieve address by ID |
| PUT | `/users/addresses/{addressId}` | Update delivery address |
| DELETE | `/users/addresses/{addressId}` | Delete delivery address |
| PATCH | `/users/addresses/{addressId}/default` | Set default address |

### 3. Order Service

**Port:** `8000`

Responsible for order creation, order retrieval, and delivery address management.

**Features:**
- Order creation.
- Order retrieval.
- Product information integration.
- User authentication using JWT.
- Integration with Authentication Service.
- Delivery address attachment to orders.
- Payment confirmation handling.
- Order status updates through payment notifications.

**Order Management APIs:**

| Method | Endpoint | Description |
|---|---|---|
| POST | `/order/createOrder` | Create an order |
| GET | `/order/get/{id}` | Retrieve order details |
| POST | `/order/placeOrder` | Place an order (implementation in progress) |
| POST | `/order/notify` | Receive payment notification |

**Delivery Address APIs:**

| Method | Endpoint | Description |
|---|---|---|
| POST | `/Deliveries/attach/{ordId}` | Attach delivery address to an order |
| GET | `/Deliveries/{ordId}/delivery-address` | Retrieve order delivery address |

### 4. Payment Service

Responsible for payment processing and communication with the Razorpay payment gateway.

**Features:**
- Razorpay payment integration.
- Payment link generation.
- Payment status handling.
- Webhook integration.
- Webhook signature verification using HMAC.
- Payment success and expiration event handling.
- Communication with Order Service.
- Order payment status notification.

**Payment Flow:**

1. The client initiates the payment process.
2. Payment Service communicates with Razorpay.
3. A payment link is generated.
4. Razorpay sends webhook notifications when payment events occur.
5. Payment Service verifies the webhook signature.
6. Payment Service extracts the order reference.
7. Payment Service notifies Order Service.
8. Order Service updates the corresponding order status.

## Inter-Service Communication

The microservices communicate through REST APIs.

| Service | Communicates With | Purpose |
|---|---|---|
| Product Service | Authentication Service | JWT authentication and authorization |
| Order Service | Product Service | Retrieve product information |
| Order Service | Authentication Service | Retrieve user delivery address |
| Payment Service | Order Service | Notify payment status |

## Authentication and Authorization Flow

The project uses JWT-based authentication with Spring Security and OAuth2 integration.

1. The user registers or logs in through Authentication Service.
2. Authentication Service authenticates the user.
3. A JWT access token is generated.
4. The client sends the JWT in the Authorization header.
5. Other secured microservices validate the JWT.
6. Role-based authorization determines whether the user can access a protected resource.

Example:

```http
Authorization: Bearer <JWT_TOKEN>
```

## Technology Stack

| Category | Technologies |
|---|---|
| Programming Language | Java |
| Backend Framework | Spring Boot |
| API Development | Spring MVC, REST APIs |
| Security | Spring Security, OAuth2, JWT |
| Password Security | BCrypt |
| ORM | Spring Data JPA, Hibernate |
| Database | MySQL |
| Caching | Redis |
| Payment Gateway | Razorpay |
| Build Tool | Maven |
| API Testing | Postman |
| Version Control | Git, GitHub |
| Webhook Integration | Razorpay Webhooks |

## Database

MySQL is used for persistent data storage.

Each microservice manages its own domain-specific data.

Examples of entities include:

- **Product Service:** Product, Category
- **Authentication Service:** User, Roles, Address
- **Order Service:** Order and related order information
- **Payment Service:** Payment-related information

## Project Structure

```text
E-Commerce-Microservices/
│
├── Product-Service/
│   ├── src/
│   ├── pom.xml
│   └── ...
│
├── Authentication/
│   ├── src/
│   ├── pom.xml
│   └── ...
│
├── Order-Service/
│   ├── src/
│   ├── pom.xml
│   └── ...
│
├── Payment-Service/
│   ├── src/
│   ├── pom.xml
│   └── ...
│
├── README.md
└── .gitignore
```

## Configuration

Each microservice has its own application configuration.

Before running the application, configure:

- MySQL database connection.
- Redis connection.
- Authentication Service issuer URI.
- Inter-service communication URLs.
- Razorpay credentials and webhook secret.

**Important:** Store sensitive credentials in environment variables. Never commit database passwords, JWT signing keys, Razorpay secrets, or other credentials to GitHub.

Example configuration:

```properties
spring.datasource.url=${DATABASE_URL}
spring.datasource.username=${DATABASE_USERNAME}
spring.datasource.password=${DATABASE_PASSWORD}

spring.security.oauth2.resourceserver.jwt.issuer-uri=${AUTH_ISSUER_URI}
```

## Running the Project

1. Clone the repository:

```bash
git clone <YOUR_GITHUB_REPOSITORY_URL>
```

2. Open each microservice separately in your IDE.

3. Configure the required database, Redis, and environment variables.

4. Start the services in the following order:

    - Authentication Service
    - Product Service
    - Order Service
    - Payment Service

5. Test the REST APIs using Postman.


