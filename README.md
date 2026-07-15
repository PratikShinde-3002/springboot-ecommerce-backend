# 🛒 E-Commerce Backend API

A RESTful E-Commerce Backend built using **Spring Boot**, **Spring Data JPA**, and **MySQL**. The project follows a clean **3-Layer Architecture (Controller → Service → Repository)** and provides APIs for managing Products, Categories, Customers, and Orders.

---

## 🚀 Features

- Product Management (CRUD)
- Category Management (CRUD)
- Customer Management (CRUD)
- Order Management (CRUD)
- Spring Data JPA & Hibernate
- MySQL Database Integration
- DTO (Data Transfer Object) Implementation
- Request Validation using Jakarta Validation
- One-to-Many & Many-to-One Relationships
- Automatic Table Creation using Hibernate
- RESTful API Design

---

## 🛠️ Tech Stack

- Java 17
- Spring Boot
- Spring Data JPA
- Hibernate
- MySQL
- Maven
- VS Code
- Postman
- Git & GitHub

---

## 📂 Project Structure

```
src
├── controller
├── service
├── repository
├── model
├── dto
├── resources
└── EcommerceBackendApplication.java
```

---



## 📌 Sample Product Request

```json
{
  "name": "Laptop",
  "description": "Gaming Laptop",
  "price": 75000,
  "quantity": 5,
  "categoryId": 1
}
```

---

## ▶️ Running the Project

### Clone Repository

```
git clone <your-github-url>
```

### Navigate to project

```
cd ecommerce-backend
```

### Configure Database

Update `application.properties`

```
spring.datasource.url=jdbc:mysql://localhost:3306/ecommerce_db
spring.datasource.username=root
spring.datasource.password=YOUR_PASSWORD
```

### Run

```
mvn spring-boot:run
```

---

## 📈 Current Project Status

✔ Product CRUD

✔ Category CRUD

✔ Customer CRUD

✔ Order CRUD

✔ DTO Layer

✔ Request Validation

✔ Entity Relationships

✔ MySQL Integration

---

## 🚧 Upcoming Features

- Global Exception Handling
- Swagger / OpenAPI
- Pagination & Sorting
- JWT Authentication
- Spring Security
- Railway Deployment
- Docker Support

---

## 👨‍💻 Author

**Pratik Shinde**

Java Backend Developer
