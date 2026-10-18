
package com.example.mortgage_los.service;

import java.util.List;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.example.mortgage_los.exception.LoanNotFoundException;
import com.example.mortgage_los.model.Loan;
import com.example.mortgage_los.repository.LoanRepository;

@Service
public class LoanService {

    private final LoanRepository loanRepository;

    public LoanService(LoanRepository loanRepository) {
        this.loanRepository = loanRepository;
    }

    // 1. Create a new loan
    public Loan createLoan(Loan loan) {
        // Ensure the database generates a new ID when creating a loan.
        loan.setId(null);

        if (loan.getBorrowerName() == null
                || loan.getBorrowerName().isBlank()) {
            loan.setBorrowerName(loan.getApplicantName());
        }

        if (loan.getApplicantName() == null
                || loan.getApplicantName().isBlank()) {
            loan.setApplicantName(loan.getBorrowerName());
        }

        // Default missing status to PENDING
        if (loan.getStatus() == null || loan.getStatus().isBlank()) {
            loan.setStatus("PENDING");
        } else {
            String status = loan.getStatus().trim().toUpperCase();

            if (!List.of("PENDING", "APPROVED", "REJECTED")
                    .contains(status)) {
                throw new ResponseStatusException(
                        HttpStatus.BAD_REQUEST,
                        "Invalid status. Allowed values: "
                                + "PENDING, APPROVED, REJECTED");
            }

            loan.setStatus(status);
        }

        return loanRepository.save(loan);
    }

    // 2. Get all loans
    public List<Loan> getAllLoans() {
        return loanRepository.findAll();
    }

    // 3. Get a loan by ID
    public Loan getLoanById(Long id) {
        return loanRepository.findById(id)
                .orElseThrow(() -> new LoanNotFoundException(id));
    }

    // 4. Update loan status
    public Loan updateLoanStatus(
            Long id,
            Map<String, String> request) {

        if (request == null
                || request.get("status") == null
                || request.get("status").isBlank()) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Status is required");
        }

        Loan loan = getLoanById(id);

        String status = request.get("status")
                .trim()
                .toUpperCase();

        if (!List.of("PENDING", "APPROVED", "REJECTED")
                .contains(status)) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Invalid status. Allowed values: "
                            + "PENDING, APPROVED, REJECTED");
        }

        loan.setStatus(status);
        return loanRepository.save(loan);
    }
}
