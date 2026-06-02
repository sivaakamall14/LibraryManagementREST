package com.library.librarymanagementrest.service;

import com.library.librarymanagementrest.model.Book;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class LibraryService {

    private List<Book> books = new ArrayList<>();

    public LibraryService() {
        // sample data
        books.add(new Book(1, "Java Basics", true));
        books.add(new Book(2, "Spring Boot Guide", true));
        books.add(new Book(3, "Data Structures", true));
    }

    // 1. Add Book
    public Book addBook(Book book) {
        books.add(book);
        return book;
    }

    // 2. View All Books
    public List<Book> getAllBooks() {
        return books;
    }

    // 3. Search Book by ID
    public Book getBookById(int id) {
        for (Book b : books) {
            if (b.getId() == id) {
                return b;
            }
        }
        return null;
    }

    // 4. Borrow Book
    public String borrowBook(int id) {
        Book book = getBookById(id);
        if (book != null && book.isAvailable()) {
            book.setAvailable(false);
            return "Book borrowed: " + book.getTitle();
        }
        return "Book not available";
    }

    // 5. Return Book
    public String returnBook(int id) {
        Book book = getBookById(id);
        if (book != null) {
            book.setAvailable(true);
            return "Book returned: " + book.getTitle();
        }
        return "Book not found";
    }
    // 6. Delete Book
public String deleteBook(int id) {
    Book book = getBookById(id);
    if (book != null) {
        books.remove(book);
        return "Book deleted: " + book.getTitle();
    }
    return "Book not found";
}
}