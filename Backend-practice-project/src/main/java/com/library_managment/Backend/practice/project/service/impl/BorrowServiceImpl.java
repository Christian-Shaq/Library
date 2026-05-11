package com.library_managment.Backend.practice.project.service.impl;

import com.library_managment.Backend.practice.project.entity.Borrow;
import com.library_managment.Backend.practice.project.repository.BorrowRepository;
import com.library_managment.Backend.practice.project.service.BorrowService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BorrowServiceImpl implements BorrowService {

    @Autowired
    private BorrowRepository borrowRepository;

    @Override
    public List<Borrow> getAllBorrows() {
        return borrowRepository.findAll();
    }

    @Override
    public Borrow getBorrowById(Long id) {
        return borrowRepository.findById(id).orElse(null);
    }

    @Override
    public Borrow createBorrow(Borrow borrow) {
        return borrowRepository.save(borrow);
    }

    @Override
    public void deleteBorrow(Long id) {
        borrowRepository.deleteById(id);
    }
}