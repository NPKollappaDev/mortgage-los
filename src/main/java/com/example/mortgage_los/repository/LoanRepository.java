package com.example.mortgage_los.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.mortgage_los.model.Loan;

public interface LoanRepository extends JpaRepository<Loan, Long> {
}