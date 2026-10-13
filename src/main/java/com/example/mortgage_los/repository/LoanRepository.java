package com.example.mortgage_los.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import com.example.mortgage_los.model.Loan;

public interface LoanRepository extends JpaRepository<Loan, Long> {

    // 1. Get all loans with pagination
    Page<Loan> findAll(Pageable pageable);

    // 2. Filter by status
    Page<Loan> findByStatusIgnoreCase(
            String status, Pageable pageable);

    // 3. Search by borrower name
    Page<Loan> findByBorrowerNameContainingIgnoreCase(
            String borrowerName, Pageable pageable);

    // 4. Search by borrower name and status together
    Page<Loan> findByBorrowerNameContainingIgnoreCaseAndStatusIgnoreCase(
            String borrowerName, String status, Pageable pageable);
}
