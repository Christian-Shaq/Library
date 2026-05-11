package com.library_managment.Backend.practice.project.repository;

import com.library_managment.Backend.practice.project.entity.Borrow;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BorrowRepository extends JpaRepository<Borrow, Long> {
}