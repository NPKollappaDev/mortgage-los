
package com.example.mortgage_los.service;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class EmiCalculatorTest {

    private final EmiCalculator calculator = new EmiCalculator();

    @Test
    void calculatesEmiCorrectly() {
        double emi = calculator.calculateEMI(2_000_000, 7.5, 20);

        assertEquals(16111.86, Math.round(emi * 100.0) / 100.0, 0.01);
    }

    @Test
    void calculatesEmiWithZeroInterest() {
        double emi = calculator.calculateEMI(120_000, 0, 1);

        assertEquals(10_000.00, emi, 0.01);
    }

    @Test
    void rejectsInvalidLoanAmount() {
        assertThrows(
                IllegalArgumentException.class,
                () -> calculator.calculateEMI(0, 7.5, 20));
    }

    @Test
    void rejectsNegativeInterestRate() {
        assertThrows(
                IllegalArgumentException.class,
                () -> calculator.calculateEMI(200_000, -1, 20));
    }
}