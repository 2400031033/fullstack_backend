package com.klu.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

import com.klu.entity.User;
import com.klu.entity.Book;
import com.klu.repository.UserRepo;
import com.klu.repository.BookRepo;

@RestController
@RequestMapping("/api")
@CrossOrigin("*")
public class AppController {

    @Autowired
    private UserRepo userRepo;

    @Autowired
    private BookRepo bookRepo;

    // 🔐 LOGIN
    @PostMapping("/login")
    public User login(@RequestBody User user) {
        return userRepo.findByEmailAndPass(user.getEmail(), user.getPass());
    }

    // 👥 GET USERS
    @GetMapping("/users")
    public List<User> getUsers() {
        return userRepo.findAll();
    }

    // 📚 GET BOOKS
    @GetMapping("/books")
    public List<Book> getBooks() {
        return bookRepo.findAll();
    }

    // ➕ ADD BOOK
    @PostMapping("/books")
    public Book addBook(@RequestBody Book book) {
        return bookRepo.save(book);
    }

    // 🔄 UPDATE BOOK
    @PutMapping("/books")
    public Book updateBook(@RequestBody Book book) {
        return bookRepo.save(book);
    }

    // ❌ DELETE BOOK
    @DeleteMapping("/books/{id}")
    public void deleteBook(@PathVariable Long id) {
        bookRepo.deleteById(id);
    }
}