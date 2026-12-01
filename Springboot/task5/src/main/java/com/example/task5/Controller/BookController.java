package com.example.task5.Controller;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.task5.model.Book;

@RestController
@RequestMapping("/books")
public class BookController {

    
    @GetMapping
    public String getAllBooks() {
        return "Displaying all books";
    }

   
    @GetMapping("/{id}")
    public String getBookById(@PathVariable int id) {
        return "Displaying book with ID: " + id;
    }

   
    @GetMapping("/search")
    public String searchByAuthor(@RequestParam String author) {
        return "Displaying books by author: " + author;
    }

   
    @PostMapping
    public String addBook(@RequestBody Book book) {
        return "Book added successfully: " + book.getTitle();
    }

  
    @PutMapping("/{id}")
    public String updateBook(@PathVariable int id,
                             @RequestBody Book book) {
        return "Book with ID " + id + " updated successfully";
    }

    @DeleteMapping("/{id}")
    public String deleteBook(@PathVariable int id) {
        return "Book with ID " + id + " deleted successfully";
    }
}