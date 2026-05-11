package com.library_managment.Backend.practice.project.service.impl;

import com.library_managment.Backend.practice.project.entity.Book;
import com.library_managment.Backend.practice.project.repository.Book_repository;
import com.library_managment.Backend.practice.project.service.BookService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BookServiceImpl implements BookService {

    @Autowired
    private Book_repository bookRepository;

    @Override
    public List<Book> findAllBooks() {
        return bookRepository.findAll();
    }

    @Override
    public Book findBookById(Long id) {
        return bookRepository.findById(id).orElse(null);
    }

    @Override
    public List<Book> findBookByBookName(String bookName) {
        return bookRepository.findBookByBookName(bookName);
    }

    @Override
    public List<Book> findAllBooksByAuthor(String author) {
        return bookRepository.findBookByBookAuthor(author);
    }

    @Override
    public List<Book> findAllBooksByAuthorAndBookName(String author, String bookName) {
        return bookRepository.findBookByBookAuthorAndBookName(author, bookName);
    }

    @Override
    public Book createBook(Book book) {
        return bookRepository.save(book);
    }

    @Override
    public Book updateBook(Book book) {

        Book existingBook = bookRepository.findById(book.getId()).orElse(null);

        if (existingBook != null) {

            existingBook.setBookName(book.getBookName());
            existingBook.setBookAuthor(book.getBookAuthor());
            existingBook.setBookISBN(book.getBookISBN());
            existingBook.setBookPublisher(book.getBookPublisher());
            existingBook.setBookDescription(book.getBookDescription());
            existingBook.setBookCategory(book.getBookCategory());
            existingBook.setBookStatus(book.getBookStatus());

            return bookRepository.save(existingBook);
        }

        return bookRepository.save(book);
    }

    @Override
    public void deleteBookById(Long id) {
        bookRepository.deleteById(id);
    }
}