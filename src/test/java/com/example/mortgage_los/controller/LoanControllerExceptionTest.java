package com.example.mortgage_los.controller;

import com.example.mortgage_los.exception.GlobalExceptionHandler;
import com.example.mortgage_los.exception.LoanNotFoundException;

import org.junit.jupiter.api.Test;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;

class LoanControllerExceptionTest {

    @Test
    void missingLoanReturnsCustomErrorMessage() {
        GlobalExceptionHandler handler = new GlobalExceptionHandler();

        Map<String, String> response =
                handler.handleLoanNotFound(
                        new LoanNotFoundException(999999L));

        assertEquals("Loan not found: 999999", response.get("error"));
    }
}
