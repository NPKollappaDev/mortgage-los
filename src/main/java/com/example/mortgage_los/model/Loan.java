package com.example.mortgage_los.model;

import java.math.BigDecimal;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

@Entity
@Table(name = "loans")
public class Loan {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Borrower name is required")
    @Column(name = "borrower_name")
    private String borrowerName;

    @NotNull(message = "Interest rate is required")
    @DecimalMin(value = "0.0",
            message = "Interest rate cannot be negative")
    @DecimalMax(value = "100.0",
            message = "Interest rate cannot exceed 100")
    @Column(name = "interest_rate")
    private BigDecimal interestRate;

    @NotNull(message = "Loan amount is required")
    @DecimalMin(value = "0.01",
            message = "Loan amount must be greater than zero")
    @Column(name = "loan_amount")
    private BigDecimal loanAmount;

    @NotNull(message = "Loan term is required")
    @Positive(message = "Loan term must be greater than zero")
    @Column(name = "term_in_years", nullable = false)
    private Integer termInYears;

    @NotBlank(message = "Applicant name is required")
    @Column(name = "applicant_name")
    private String applicantName;

    private String status;

    public Loan() {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getBorrowerName() {
        return borrowerName;
    }

    public void setBorrowerName(String borrowerName) {
        this.borrowerName = borrowerName;
    }

    public BigDecimal getInterestRate() {
        return interestRate;
    }

    public void setInterestRate(BigDecimal interestRate) {
        this.interestRate = interestRate;
    }

    public BigDecimal getLoanAmount() {
        return loanAmount;
    }

    public void setLoanAmount(BigDecimal loanAmount) {
        this.loanAmount = loanAmount;
    }

    public Integer getTermInYears() {
        return termInYears;
    }

    public void setTermInYears(Integer termInYears) {
        this.termInYears = termInYears;
    }

    public String getApplicantName() {
        return applicantName;
    }

    public void setApplicantName(String applicantName) {
        this.applicantName = applicantName;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}