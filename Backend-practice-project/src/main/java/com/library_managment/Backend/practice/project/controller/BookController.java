package com.library_managment.Backend.practice.project.controller;

import com.library_managment.Backend.practice.project.entity.Book;
import com.library_managment.Backend.practice.project.repository.Book_repository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/books")
@CrossOrigin(origins = "http://localhost:3000")
public class BookController {

    @Autowired
    private Book_repository bookRepository;

    @GetMapping
    public List<Book> getAllBooks() {
        return bookRepository.findAll();
    }
}