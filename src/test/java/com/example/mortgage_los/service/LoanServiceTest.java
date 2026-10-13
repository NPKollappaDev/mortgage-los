package com.example.mortgage_los.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

import com.example.mortgage_los.model.Loan;
import com.example.mortgage_los.repository.LoanRepository;
import com.example.mortgage_los.exception.LoanNotFoundException;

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
        loan.setBorrowerName("Kollappa Test");
        loan.setApplicantName("Kollappa Test");
        loan.setInterestRate(new BigDecimal("7.5"));
        loan.setLoanAmount(new BigDecimal("200000"));
        loan.setTermInYears(20);
        loan.setStatus("PENDING");
    }

    @Test
    void createLoanShouldSetDefaultStatus() {
        loan.setStatus(null);

        when(loanRepository.save(any(Loan.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        Loan result = loanService.createLoan(loan);

        assertEquals("PENDING", result.getStatus());
    }

    @Test
    void getAllLoansShouldReturnLoans() {
        when(loanRepository.findAll()).thenReturn(List.of(loan));

        List<Loan> result = loanService.getAllLoans();

        assertEquals(1, result.size());
        assertEquals("Kollappa Test", result.get(0).getBorrowerName());
    }

    @Test
    void getLoanByIdShouldReturnLoanWhenItExists() {
        when(loanRepository.findById(1L))
                .thenReturn(Optional.of(loan));

        Loan result = loanService.getLoanById(1L);

        assertEquals(1L, result.getId());
    }

    @Test
    void getLoanByIdShouldThrowWhenLoanDoesNotExist() {
        when(loanRepository.findById(99L))
                .thenReturn(Optional.empty());

        LoanNotFoundException exception = assertThrows(
                LoanNotFoundException.class,
                () -> loanService.getLoanById(99L));

        assertEquals("Loan not found: 99", exception.getMessage());
    }

    @Test
    void updateLoanStatusShouldUpdateValidStatus() {
        when(loanRepository.findById(1L))
                .thenReturn(Optional.of(loan));

        when(loanRepository.save(any(Loan.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        Loan result = loanService.updateLoanStatus(
                1L,
                Map.of("status", "APPROVED"));

        assertEquals("APPROVED", result.getStatus());
        verify(loanRepository).save(loan);
    }

    @Test
    void updateLoanStatusShouldRejectInvalidStatus() {
        when(loanRepository.findById(1L))
                .thenReturn(Optional.of(loan));

        ResponseStatusException exception = assertThrows(
                ResponseStatusException.class,
                () -> loanService.updateLoanStatus(
                        1L,
                        Map.of("status", "COMPLETED")));

        assertEquals(HttpStatus.BAD_REQUEST, exception.getStatusCode());
    }
}