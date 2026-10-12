package com.example.mortgage_los.service;

import com.example.mortgage_los.exception.LoanNotFoundException;
import com.example.mortgage_los.model.Loan;
import com.example.mortgage_los.repository.LoanRepository;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class LoanServiceTest {

    @Mock
    private LoanRepository loanRepository;

    @InjectMocks
    private LoanService loanService;

    private Loan loan;

    @BeforeEach
    void setUp() {
        loan = new Loan();
        loan.setId(1L);
        loan.setApplicantName("Test Borrower");
        loan.setLoanAmount(new BigDecimal("150000.00"));
        loan.setTermInYears(30);
        loan.setStatus("PENDING");
    }

    @Test
    void createLoanShouldSaveLoan() {
        when(loanRepository.save(any(Loan.class))).thenReturn(loan);

        Loan result = loanService.createLoan(loan);

        assertNotNull(result);
        assertEquals("Test Borrower", result.getApplicantName());
        assertEquals("PENDING", result.getStatus());

        verify(loanRepository).save(loan);
    }

    @Test
    void getAllLoansShouldReturnLoans() {
        when(loanRepository.findAll()).thenReturn(List.of(loan));

        List<Loan> result = loanService.getAllLoans();

        assertEquals(1, result.size());
        assertEquals("Test Borrower", result.get(0).getApplicantName());

        verify(loanRepository).findAll();
    }

    @Test
    void getLoanByIdShouldReturnLoan() {
        when(loanRepository.findById(1L)).thenReturn(Optional.of(loan));

        Loan result = loanService.getLoanById(1L);

        assertEquals(1L, result.getId());
        assertEquals("PENDING", result.getStatus());
    }

    @Test
    void getLoanByIdShouldThrowWhenLoanDoesNotExist() {
        when(loanRepository.findById(99L)).thenReturn(Optional.empty());

        assertThrows(
                LoanNotFoundException.class,
                () -> loanService.getLoanById(99L)
        );
    }

    @Test
    void updateLoanStatusShouldSaveUpdatedStatus() {
        when(loanRepository.findById(1L)).thenReturn(Optional.of(loan));
        when(loanRepository.save(any(Loan.class))).thenReturn(loan);

        Loan result = loanService.updateLoanStatus(
                1L, Map.of("status", "APPROVED")
        );

        assertEquals("APPROVED", result.getStatus());
        verify(loanRepository).save(loan);
    }

    @Test
    void updateLoanStatusShouldRejectInvalidStatus() {
        when(loanRepository.findById(1L)).thenReturn(Optional.of(loan));

        assertThrows(
                IllegalArgumentException.class,
                () -> loanService.updateLoanStatus(
                        1L, Map.of("status", "INVALID")
                )
        );

        verify(loanRepository, never()).save(any(Loan.class));
    }
}
