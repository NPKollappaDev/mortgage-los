package com.example.mortgage_los.controller;

import java.util.List;
import java.util.Map;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

import com.example.mortgage_los.model.Loan;
import com.example.mortgage_los.repository.LoanRepository;
import com.example.mortgage_los.service.LoanService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/loans")
public class LoanController {

    private final LoanService loanService;
    private final LoanRepository loanRepository;

    public LoanController(
            LoanService loanService,
            LoanRepository loanRepository) {
        this.loanService = loanService;
        this.loanRepository = loanRepository;
    }

    // 1. Create a loan
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Loan createLoan(@Valid @RequestBody Loan loan) {
        return loanService.createLoan(loan);
    }

    // 2. Search, filter, paginate and sort loans
    @GetMapping
    public Page<Loan> getAllLoans(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "id") String sortBy,
            @RequestParam(defaultValue = "desc") String direction,
            @RequestParam(required = false) String status,
            @RequestParam(required = false) String borrowerName) {

        if (page < 0 || size < 1 || size > 100) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Page must be 0 or greater; size must be between 1 and 100");
        }

        List<String> allowedSortFields = List.of(
                "id", "borrowerName", "applicantName",
                "loanAmount", "interestRate", "termInYears", "status");

        if (!allowedSortFields.contains(sortBy)) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST, "Invalid sort field");
        }

        Sort sort;
        if ("asc".equalsIgnoreCase(direction)) {
            sort = Sort.by(sortBy).ascending();
        } else if ("desc".equalsIgnoreCase(direction)) {
            sort = Sort.by(sortBy).descending();
        } else {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Direction must be asc or desc");
        }

        if (status != null && !status.isBlank()) {
            status = status.trim().toUpperCase();

            if (!List.of("PENDING", "APPROVED", "REJECTED")
                    .contains(status)) {
                throw new ResponseStatusException(
                        HttpStatus.BAD_REQUEST,
                        "Status must be PENDING, APPROVED, or REJECTED");
            }
        }

        Pageable pageable = PageRequest.of(page, size, sort);

        if (borrowerName != null && !borrowerName.isBlank()) {
            borrowerName = borrowerName.trim();

            if (status != null && !status.isBlank()) {
                return loanRepository
                        .findByBorrowerNameContainingIgnoreCaseAndStatusIgnoreCase(
                                borrowerName, status, pageable);
            }

            return loanRepository
                    .findByBorrowerNameContainingIgnoreCase(
                            borrowerName, pageable);
        }

        if (status != null && !status.isBlank()) {
            return loanRepository.findByStatusIgnoreCase(status, pageable);
        }

        return loanRepository.findAll(pageable);
    }

    // 3. Get a loan by ID
    @GetMapping("/{id}")
    public Loan getLoanById(@PathVariable Long id) {
        return loanService.getLoanById(id);
    }

    // 4. Update loan status
    @PatchMapping("/{id}/status")
    public Loan updateLoanStatus(
            @PathVariable Long id,
            @RequestBody Map<String, String> request) {
        return loanService.updateLoanStatus(id, request);
    }
}
