
# StayHUB

StayHUB is a Spring Boot backend for a PG and property rental management platform.

It provides secure REST APIs for **Tenants, Property Owners, and Administrators** to manage users, properties, room types, bed availability, and bookings.

---

## 🚀 Features

### 🔐 Authentication & Security

- User registration
- User login
- JWT-based authentication
- Role-based authorization
- Password encryption using BCrypt
- Protected REST APIs
- Custom `401 Unauthorized` and `403 Forbidden` handling
- Stateless authentication using Spring Security

### 🏠 Property Management

- Owners can create properties
- Admin approval workflow
- Owners can update properties
- Owners can delete properties
- Public property listing
- Public property details
- Property image upload using Cloudinary

### 🛏️ Room Type Management

- Owners can add room types to approved properties
- View room types by property
- Update room types
- Delete room types
- Track total beds
- Track available beds

### 📅 Booking Management

- Tenants can create booking requests
- New bookings start with `PENDING` status
- Owners can view pending booking requests
- Owners can confirm bookings
- Owners can reject bookings
- Tenants can cancel bookings
- Confirming a booking changes its status to `CONFIRMED`
- Available beds decrease when a booking is confirmed
- Cancelling a confirmed booking restores the available bed

---

# 📋 Booking Workflow

```text
                    Tenant
                       |
                       | Create Booking
                       v
                   ┌─────────┐
                   │ PENDING │
                   └────┬────┘
                        |
             ┌──────────┴──────────┐
             |                     |
       Owner Confirms        Owner Rejects
             |                     |
             v                     v
       ┌───────────┐         ┌──────────┐
       │ CONFIRMED │         │ REJECTED │
       └─────┬─────┘         └──────────┘
             |
             | Tenant Cancels
             v
       ┌───────────┐
       │ CANCELLED │
       └───────────┘
````

### Bed Availability

When a booking is confirmed:

```text
availableBeds = availableBeds - 1
```

When a confirmed booking is cancelled:

```text
availableBeds = availableBeds + 1
```

---

# 👥 User Roles

| Role       | Responsibilities                                                       |
| ---------- | ---------------------------------------------------------------------- |
| **TENANT** | Register, login, view properties, create bookings, cancel bookings     |
| **OWNER**  | Manage properties, manage room types, view and manage booking requests |
| **ADMIN**  | Approve properties and perform administrative operations               |

---

# 🛠️ Technology Stack

| Technology                   | Purpose                          |
| ---------------------------- | -------------------------------- |
| **Java 17**                  | Backend programming language     |
| **Spring Boot**              | Backend framework                |
| **Spring Security**          | Authentication and authorization |
| **JWT**                      | Stateless authentication         |
| **Spring Data JPA**          | Data access layer                |
| **Hibernate**                | ORM                              |
| **MySQL**                    | Relational database              |
| **Maven**                    | Build and dependency management  |
| **Cloudinary**               | Property image storage           |
| **REST API**                 | Client-server communication      |
| **JUnit / Spring Boot Test** | Testing                          |

---

# 🏗️ Architecture

StayHUB follows a layered backend architecture.

```text
┌─────────────────────┐
│      REST Client    │
│   Postman / Frontend│
└──────────┬──────────┘
           │
           v
┌─────────────────────┐
│     Controller      │
│   REST API Layer    │
└──────────┬──────────┘
           │
           v
┌─────────────────────┐
│       Service       │
│   Business Logic    │
└──────────┬──────────┘
           │
           v
┌─────────────────────┐
│     Repository      │
│    Data Access      │
└──────────┬──────────┘
           │
           v
┌─────────────────────┐
│        MySQL        │
│      Database       │
└─────────────────────┘
```

---

# 🔒 Security Architecture

JWT authentication is implemented using Spring Security and a custom JWT authentication filter.

```text
Client
  |
  | Authorization: Bearer <JWT>
  v
JwtAuthenticationFilter
  |
  | Validate JWT
  v
Spring Security
  |
  | Check Role
  v
Controller
  |
  v
Service
  |
  v
Repository
  |
  v
MySQL
```

Protected APIs require:

```http
Authorization: Bearer <JWT>
```

---

# 📁 Project Structure

```text
stayhub/
│
├── docs/
│   ├── 01-Product-Definition.md
│   ├── 02-SRS.md
│   ├── 03-Decision-Log.md
│   ├── 04-User-Stories.md
│   ├── 05-Business-Rules.md
│   ├── 06-Database-Design.md
│   ├── 07-API-Design.md
│   ├── 08-System-Architecture.md
│   └── 09-Development-Roadmap.md
│
└── stayhub-backend/
    │
    ├── src/
    │   ├── main/
    │   │   ├── java/com/stayhub/
    │   │   │
    │   │   ├── admin/
    │   │   ├── auth/
    │   │   ├── booking/
    │   │   ├── config/
    │   │   ├── exception/
    │   │   ├── property/
    │   │   ├── role/
    │   │   ├── roomtype/
    │   │   ├── security/
    │   │   └── user/
    │   │
    │   │   └── resources/
    │   │       └── application.properties
    │   │
    │   └── test/
    │
    ├── .gitignore
    ├── pom.xml
    ├── mvnw
    ├── mvnw.cmd
    └── README.md
```

---

# ⚙️ Configuration

Sensitive configuration is managed using environment variables and is **not committed to GitHub**.

The application uses the following environment variables:

```text
DB_USERNAME
DB_PASSWORD
DB_URL
JWT_SECRET
CLOUDINARY_CLOUD_NAME
CLOUDINARY_API_KEY
CLOUDINARY_API_SECRET
```

The `application.properties` file uses environment variables instead of storing sensitive credentials directly.

Example:

```properties
spring.application.name=stayhub-backend

server.port=8082

spring.datasource.username=${DB_USERNAME}
spring.datasource.url=${DB_URL:jdbc:mysql://localhost:3306/stayhub}
spring.datasource.password=${DB_PASSWORD}

spring.datasource.driverClassName=com.mysql.cj.jdbc.Driver

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.format_sql=true

jwt.secret=${JWT_SECRET}
jwt.expiration=86400000

cloudinary.cloud-name=${CLOUDINARY_CLOUD_NAME}
cloudinary.api-key=${CLOUDINARY_API_KEY}
cloudinary.api-secret=${CLOUDINARY_API_SECRET}

spring.servlet.multipart.max-file-size=10MB
spring.servlet.multipart.max-request-size=10MB
```

---

# 🔑 Environment Variables

Create a local `.env` file inside the backend project.

Example:

```env
DB_USERNAME=root
DB_PASSWORD=your_mysql_password
DB_URL=jdbc:mysql://localhost:3306/stayhub

JWT_SECRET=your_jwt_secret

CLOUDINARY_CLOUD_NAME=your_cloud_name
CLOUDINARY_API_KEY=your_api_key
CLOUDINARY_API_SECRET=your_api_secret
```

> **Important:** Never commit `.env` to GitHub.

The `.env` file is excluded from Git using `.gitignore`.

---

# 🗄️ Database Setup

StayHUB uses MySQL.

Create the database before running the application:

```sql
CREATE DATABASE stayhub;
```

Make sure the MySQL server is running.

The application automatically creates and updates the required tables using:

```properties
spring.jpa.hibernate.ddl-auto=update
```

---

# 📦 Prerequisites

Before running the project, make sure you have:

* Java 17 or later
* MySQL 8+
* Git
* IntelliJ IDEA or another Java IDE
* Postman for API testing

The project includes the **Maven Wrapper**, so Maven does not need to be installed separately.

---

# ▶️ Running the Project

## 1. Clone the Repository

```bash
git clone https://github.com/srujankumar656/stayhub.git
```

## 2. Navigate to the Backend

```bash
cd stayhub/stayhub-backend
```

## 3. Create the Database

```sql
CREATE DATABASE stayhub;
```

## 4. Configure Environment Variables

Create the local `.env` file and add your own credentials.

## 5. Run the Application

### Windows

```powershell
.\mvnw.cmd spring-boot:run
```

### Linux / macOS

```bash
./mvnw spring-boot:run
```

The application runs on:

```text
http://localhost:8082
```

---

# 🧪 Testing

The project includes Spring Boot/JUnit tests and uses Maven for test execution.

### Windows

```powershell
.\mvnw.cmd clean test
```

### Linux / macOS

```bash
./mvnw clean test
```

---

# 🔌 API Overview

## Authentication

### Register

```http
POST /api/users/register
```

### Login

```http
POST /api/auth/login
```

---

# 🏠 Property APIs

### Get Properties

```http
GET /api/properties/**
```

### Create Property

```http
POST /api/properties/**
```

**Required role:** `OWNER`

### Update Property

```http
PUT /api/properties/**
```

**Required role:** `OWNER`

### Delete Property

```http
DELETE /api/properties/**
```

**Required role:** `OWNER`

---

# 🛏️ Room Type APIs

### Get Room Types

```http
GET /api/properties/{propertyId}/room-types
```

### Add Room Type

```http
POST /api/properties/{propertyId}/room-types
```

**Required role:** `OWNER`

### Update Room Type

```http
PUT /api/room-types/{id}
```

**Required role:** `OWNER`

### Delete Room Type

```http
DELETE /api/room-types/{id}
```

**Required role:** `OWNER`

---

# 📅 Booking APIs

### Create Booking

```http
POST /api/bookings
```

**Required role:** `TENANT`

### Get Pending Bookings

```http
GET /api/bookings/owner/pending
```

**Required role:** `OWNER`

### Confirm Booking

```http
PUT /api/bookings/{bookingId}/confirm
```

**Required role:** `OWNER`

### Reject Booking

```http
PUT /api/bookings/{bookingId}/reject
```

**Required role:** `OWNER`

### Cancel Booking

```http
PUT /api/bookings/{bookingId}/cancel
```

**Required role:** `TENANT`

---

# 🔐 Authorization

Protected endpoints require a valid JWT.

Add the following header in Postman:

```http
Authorization: Bearer <JWT>
```

Example:

```text
Authorization: Bearer eyJhbGciOiJIUzI1NiJ9...
```

---

# 🛡️ Authorization Matrix

| API                   | Access |
| --------------------- | ------ |
| Register              | Public |
| Login                 | Public |
| View Properties       | Public |
| Create Property       | OWNER  |
| Update Property       | OWNER  |
| Delete Property       | OWNER  |
| View Room Types       | Public |
| Add Room Type         | OWNER  |
| Update Room Type      | OWNER  |
| Delete Room Type      | OWNER  |
| Create Booking        | TENANT |
| View Pending Bookings | OWNER  |
| Confirm Booking       | OWNER  |
| Reject Booking        | OWNER  |
| Cancel Booking        | TENANT |
| Admin APIs            | ADMIN  |

---

# 🔄 Property Approval Workflow

Properties follow an admin approval process.

```text
OWNER
  |
  | Create Property
  v
PENDING
  |
  | Admin Approves
  v
APPROVED
  |
  | Owner manages room types
  v
ROOM TYPES
```

Owners can add room types only after the property has been approved.

---

# 🧑‍💼 Role-Based Workflow

### Tenant

```text
Register
   |
   v
Login
   |
   v
Receive JWT
   |
   v
View Properties
   |
   v
Create Booking
   |
   v
Wait for Owner
   |
   v
Booking Confirmed / Rejected
   |
   v
Cancel if Required
```

### Owner

```text
Login
   |
   v
Receive JWT
   |
   v
Create Property
   |
   v
Wait for Admin Approval
   |
   v
Add Room Types
   |
   v
Manage Availability
   |
   v
View Booking Requests
   |
   v
Confirm / Reject Booking
```

### Admin

```text
Login
   |
   v
Receive JWT
   |
   v
Access Admin APIs
   |
   v
Review Properties
   |
   v
Approve Properties
```

---

# 📊 Booking Statuses

StayHUB uses the following booking states:

```text
PENDING
CONFIRMED
REJECTED
CANCELLED
```

Main transitions:

```text
PENDING
   |
   ├──> CONFIRMED
   |
   └──> REJECTED

CONFIRMED
   |
   └──> CANCELLED
```

---

# 🚨 Error Handling

The application provides centralized API error handling for common situations such as:

* Invalid request data
* Resource not found
* Duplicate user information
* Unauthorized requests
* Forbidden operations
* Invalid JWT
* Business rule violations

Protected endpoints return appropriate HTTP status codes such as:

```text
401 Unauthorized
403 Forbidden
400 Bad Request
404 Not Found
```

---

# 🧩 Design Approach

The project follows separation of concerns using:

```text
Controller
    ↓
Service
    ↓
Repository
    ↓
Database
```

### Controller Layer

Responsible for:

* Receiving HTTP requests
* Request validation
* Returning API responses

### Service Layer

Responsible for:

* Business logic
* Validation
* Booking workflow
* Availability management
* Role-specific operations

### Repository Layer

Responsible for:

* Database access
* Entity persistence
* Query operations

### Security Layer

Responsible for:

* JWT generation and validation
* Authentication
* Role-based authorization
* Security filter processing

---

# 📈 Future Improvements

* [ ] Frontend application
* [ ] Online payment integration
* [ ] Booking history APIs
* [ ] Email/SMS notifications
* [ ] Advanced property filtering
* [ ] Pagination and sorting
* [ ] Production deployment
* [ ] Docker support
* [ ] Additional automated integration tests
* [ ] API documentation using Swagger / OpenAPI

---

# 📌 Project Status

## Backend MVP Completed

The core StayHUB backend functionality has been implemented, including:

* User registration
* User login
* JWT authentication
* Role-based authorization
* Property management
* Admin property approval
* Room type management
* Bed availability management
* Booking management
* Booking confirmation and rejection
* Booking cancellation
* Cloudinary image upload
* Exception handling
* Environment-based secret configuration

The backend has been tested using Postman and Maven/Spring Boot testing.

---

# 🔮 Future Vision

StayHUB can be extended into a complete PG and rental management platform with:

```text
                StayHUB
                   |
       ┌───────────┼───────────┐
       |           |           |
    Tenant       Owner       Admin
       |           |           |
       └───────────┼───────────┘
                   |
              REST API
                   |
            Spring Boot
                   |
       ┌───────────┼───────────┐
       |           |           |
     MySQL     Cloudinary     JWT
```

A future frontend can consume the existing REST APIs to provide a complete web application.

---

# 👨‍💻 Author

**Srujan Kumar**

### GitHub

[https://github.com/srujankumar656](https://github.com/srujankumar656)

---

# 📄 License

This project is currently intended as a personal/portfolio project.

```
```
