 Library Management REST API

 1.  Project Overview
 
This is a simple Spring Boot REST API application for managing a library system. 

It allows users to perform CRUD operations on books such as adding, viewing, borrowing, returning, and deleting books.



2.   Technologies Used

1. Java 21  
2. Spring Boot  
3. Maven  
4. REST API  



3.   Architecture
The project follows a layered architecture:

Controller → Service → Model

1. Controller: Handles HTTP requests and maps API endpoints
2. Service: Contains business logic
3. Model: Represents the Book entity



4.  Features

- Add a new book
- View all books
- Get book by ID
- Borrow a book
- Return a book
- Delete a book



5.  REST API Endpoints

The application exposes the following RESTful web services:

GET /api/books
Returns all books available in the system.

GET /api/books/{id}
Returns a specific book based on its ID.

POST /api/books
Adds a new book to the system.

PUT /api/books/borrow/{id}
Marks a book as borrowed by changing its availability status.

PUT /api/books/return/{id}
Marks a borrowed book as returned and sets it back to available.

DELETE /api/books/{id}
Removes a book from the system using its ID.

All endpoints were implemented using Spring Boot REST controllers.



6.  How to Run

```bash
./mvnw spring-boot:run
