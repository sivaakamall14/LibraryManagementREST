# Library Management REST API

##  Project Overview
This is a simple Spring Boot REST API application for managing a library system.  
It allows users to perform CRUD operations on books such as adding, viewing, borrowing, returning, and deleting books.

---

##  Framework Used
- Spring Boot
- Spring Web (REST API)
- Java 21

---

##  Architecture
The project follows a layered architecture:

Controller → Service → Model

- Controller: Handles HTTP requests and maps API endpoints
- Service: Contains business logic
- Model: Represents the Book entity

---

## 📦 Features
- Add a new book
- View all books
- Get book by ID
- Borrow a book
- Return a book
- Delete a book

---

##  REST API Endpoints

| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | /api/books | Get all books |
| GET | /api/books/{id} | Get book by ID |
| POST | /api/books | Add new book |
| PUT | /api/books/borrow/{id} | Borrow a book |
| PUT | /api/books/return/{id} | Return a book |
| DELETE | /api/books/{id} | Delete a book |

---

##  How to Run

```bash
./mvnw spring-boot:run