package com.library_managment.Backend.practice.project.service;

import com.library_managment.Backend.practice.project.entity.Borrow;

import java.util.List;

public interface BorrowService {

    List<Borrow> getAllBorrows();

    Borrow getBorrowById(Long id);

    Borrow createBorrow(Borrow borrow);

    void deleteBorrow(Long id);
}