
package com.example.mortgage_los.service;

import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Service;

import com.example.mortgage_los.exception.LoanNotFoundException;
import com.example.mortgage_los.model.Loan;
import com.example.mortgage_los.repository.LoanRepository;

@Service
public class LoanService {

    private final LoanRepository loanRepository;

    public LoanService(LoanRepository loanRepository) {
        this.loanRepository = loanRepository;
    }

    public Loan createLoan(Loan loan) {
        if (loan.getStatus() == null || loan.getStatus().isBlank()) {
            loan.setStatus("PENDING");
        }
        return loanRepository.save(loan);
    }

    public List<Loan> getAllLoans() {
        return loanRepository.findAll();
    }

    public Loan getLoanById(Long id) {
        return loanRepository.findById(id)
                .orElseThrow(() -> new LoanNotFoundException(id));
    }

    public Loan updateLoanStatus(Long id, Map<String, String> request) {
        Loan loan = getLoanById(id);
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
