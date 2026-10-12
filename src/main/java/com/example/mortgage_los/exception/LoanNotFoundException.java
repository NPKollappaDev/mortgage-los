package com.example.mortgage_los.exception;

public class LoanNotFoundException extends RuntimeException {

    public LoanNotFoundException(Long id) {
        super("Loan not found: " + id);
    }
}
