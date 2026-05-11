package com.library_managment.Backend.practice.project.service;

import com.library_managment.Backend.practice.project.entity.Book;

import java.util.List;

public interface BookService {

    List<Book> findAllBooks();

    Book findBookById(Long id);

    List<Book> findBookByBookName(String bookName);

    List<Book> findAllBooksByAuthor(String author);

    List<Book> findAllBooksByAuthorAndBookName(String author, String bookName);

    Book createBook(Book book);

    Book updateBook(Book book);

    void deleteBookById(Long id);
}