package com.library_managment.Backend.practice.project.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "book")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Book {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "book_name")
    private String bookName;

    @Column(name = "book_author")
    private String bookAuthor;

    @Column(name = "book_isbn")
    private String bookISBN;

    @Column(name = "book_publisher")
    private String bookPublisher;

    @Column(name = "book_description")
    private String bookDescription;

    @Column(name = "book_category")
    private String bookCategory;

    @Column(name = "book_status")
    private String bookStatus;
}