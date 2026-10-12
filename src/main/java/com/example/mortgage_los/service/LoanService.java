package com.example.mortgage_los.service;

import java.util.List;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.example.mortgage_los.model.Loan;
import com.example.mortgage_los.repository.LoanRepository;

@Service
public class LoanService {

    private final LoanRepository loanRepository;

    public LoanService(LoanRepository loanRepository) {
        this.loanRepository = loanRepository;
    }

    // Create a new loan
    public Loan createLoan(Loan loan) {
        if (loan.getStatus() == null || loan.getStatus().isBlank()) {
            loan.setStatus("PENDING");
        }

        return loanRepository.save(loan);
    }

    // Get all loans
    public List<Loan> getAllLoans() {
        return loanRepository.findAll();
    }

    // Get a loan by ID
    public Loan getLoanById(Long id) {
        return loanRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Loan not found with ID: " + id));
    }

    // Update loan status
    public Loan updateLoanStatus(Long id, Map<String, String> request) {
        if (request == null
                || request.get("status") == null
                || request.get("status").isBlank()) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Status is required");
        }

        Loan loan = getLoanById(id);
        String status = request.get("status").trim().toUpperCase();

        if (!List.of("PENDING", "APPROVED", "REJECTED").contains(status)) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Invalid status. Allowed values: PENDING, APPROVED, REJECTED");
        }

        loan.setStatus(status);

        return loanRepository.save(loan);
    }
}