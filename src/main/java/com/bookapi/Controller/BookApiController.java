package com.bookapi.Controller;

import com.bookapi.Model.Book;
import com.bookapi.Services.bookapiServies;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/books")
public class BookApiController {

    // Service object
    private bookapiServies bookService = new bookapiServies();

    // 🔹 Get all books
    @GetMapping
    public List<Book> getAllBooks() {
        return bookService.getBooks();
    }

    // 🔹 Get book by id
    @GetMapping("/{id}")
    public Book getBookById(@PathVariable int id) {
        return bookService.getbookById(id);
    }

    // 🔹 Add new book
    @PostMapping
    public String addBook(@RequestBody Book book) {
        bookService.addbook(book);
        return "Book Added Successfully!";
    }

    // 🔹 Update book
    @PutMapping("/{id}")
    public String updateBook(@PathVariable int id, @RequestBody Book book) {
        bookService.updatebook(id, book);
        return "Book Updated Successfully!";
    }

    // 🔹 Delete book
    @DeleteMapping("/{id}")
    public String deleteBook(@PathVariable int id) {
        bookService.deletebook(id);
        return "Book Deleted Successfully!";
    }
}
