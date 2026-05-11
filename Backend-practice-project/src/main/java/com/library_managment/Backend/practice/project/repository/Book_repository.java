package com.library_managment.Backend.practice.project.repository;

import com.library_managment.Backend.practice.project.entity.Book;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface Book_repository extends JpaRepository<Book, Long> {

    List<Book> findBookByBookName(String bookName);

    List<Book> findBookByBookAuthor(String bookAuthor);

    List<Book> findBookByBookAuthorAndBookName(String bookAuthor, String bookName);
}