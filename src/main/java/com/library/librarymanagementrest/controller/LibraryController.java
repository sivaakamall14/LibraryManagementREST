package com.library.librarymanagementrest.controller;

import com.library.librarymanagementrest.model.Book;
import com.library.librarymanagementrest.service.LibraryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/books")
public class LibraryController {

    @Autowired
    private LibraryService service;

    // 1. Get all books
    @GetMapping
    public List<Book> getAllBooks() {
        return service.getAllBooks();
    }

    // 2. Get book by ID
    @GetMapping("/{id}")
    public Book getBookById(@PathVariable int id) {
        return service.getBookById(id);
    }

    // 3. Add new book
    @PostMapping
    public Book addBook(@RequestBody Book book) {
        return service.addBook(book);
    }

    // 4. Borrow book
    @PutMapping("/borrow/{id}")
    public String borrowBook(@PathVariable int id) {
        return service.borrowBook(id);
    }

    // 5. Return book
    @PutMapping("/return/{id}")
    public String returnBook(@PathVariable int id) {
        return service.returnBook(id);
    }

    @DeleteMapping("/{id}")
public String deleteBook(@PathVariable int id) {
    return service.deleteBook(id);
}
}