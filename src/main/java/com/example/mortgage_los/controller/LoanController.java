
package com.example.mortgage_los.controller;

import java.util.List;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import com.example.mortgage_los.exception.LoanNotFoundException;
import com.example.mortgage_los.model.Loan;
import com.example.mortgage_los.repository.LoanRepository;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/loans")
public class LoanController {

    private final LoanRepository loanRepository;

    public LoanController(LoanRepository loanRepository) {
        this.loanRepository = loanRepository;
    }

    // 1. Create a new loan with validation
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Loan createLoan(@Valid @RequestBody Loan loan) {
        if (loan.getStatus() == null || loan.getStatus().isBlank()) {
            loan.setStatus("PENDING");
        }
        return loanRepository.save(loan);
    }

    // 2. Get all loans
    @GetMapping
    public List<Loan> getAllLoans() {
        return loanRepository.findAll();
    }

    // 3. Get a loan by ID
    @GetMapping("/{id}")
    public Loan getLoanById(@PathVariable Long id) {
        return loanRepository.findById(id)
                .orElseThrow(() -> new LoanNotFoundException(id));
    }

    // 4. Update loan status
    @PatchMapping("/{id}/status")
    public Loan updateLoanStatus(
            @PathVariable Long id,
            @RequestBody Map<String, String> request) {

        Loan loan = loanRepository.findById(id)
                .orElseThrow(() -> new LoanNotFoundException(id));

        String status = request.get("status");

        if (status == null ||
                !(status.equals("PENDING")
                || status.equals("APPROVED")
                || status.equals("REJECTED"))) {
            throw new IllegalArgumentException(
                    "Status must be PENDING, APPROVED, or REJECTED");
        }

        loan.setStatus(status);
        return loanRepository.save(loan);
    }
}
