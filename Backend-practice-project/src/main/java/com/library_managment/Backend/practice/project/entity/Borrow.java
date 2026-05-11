package com.library_managment.Backend.practice.project.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;

@Entity
@Table(name = "borrow")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Borrow {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "borrow_id")
    private Long borrowId;

    @Column(name = "borrow_date")
    private LocalDate borrowDate;

    @Column(name = "borrow_return_date")
    private LocalDate borrowReturnDate;

    @Column(name = "borrow_status")
    private String borrowStatus;

    @ManyToOne
    @JoinColumn(name = "borrow_book_id")
    private Book book;
}