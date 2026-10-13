package com.example.mortgage_los.service;

import org.springframework.stereotype.Service;

@Service
public class EmiCalculator {

    public double calculateEMI(
            double principal,
            double annualInterestRate,
            int termInYears) {

        if (principal <= 0 || annualInterestRate < 0 || termInYears <= 0) {
            throw new IllegalArgumentException(
                    "Principal and term must be positive; interest rate cannot be negative");
        }

        int months = termInYears * 12;
        double monthlyRate = annualInterestRate / 12 / 100;

        if (monthlyRate == 0) {
            return principal / months;
        }

        double factor = Math.pow(1 + monthlyRate, months);

        return principal * monthlyRate * factor / (factor - 1);
    }
}
