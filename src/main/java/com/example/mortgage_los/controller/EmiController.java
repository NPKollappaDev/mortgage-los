
package com.example.mortgage_los.controller;

import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

import com.example.mortgage_los.service.EmiCalculator;

@RestController
@RequestMapping("/api/emi")
public class EmiController {

    private final EmiCalculator emiCalculator;

    public EmiController(EmiCalculator emiCalculator) {
        this.emiCalculator = emiCalculator;
    }

    @GetMapping("/calculate")
    public Map<String, Object> calculateEMI(
            @RequestParam double principal,
            @RequestParam double annualInterestRate,
            @RequestParam int termInYears) {

        if (!Double.isFinite(principal)
                || !Double.isFinite(annualInterestRate)
                || principal <= 0
                || annualInterestRate < 0
                || annualInterestRate > 100
                || termInYears <= 0
                || termInYears > 50) {

            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Principal must be positive, interest rate must be 0-100, and term must be 1-50 years");
        }

        double monthlyEMI = emiCalculator.calculateEMI(
                principal, annualInterestRate, termInYears);

        double totalRepayment = monthlyEMI * termInYears * 12;
        double totalInterest = totalRepayment - principal;

        return Map.of(
                "principal", round(principal),
                "annualInterestRate", annualInterestRate,
                "termInYears", termInYears,
                "monthlyEMI", round(monthlyEMI),
                "totalRepayment", round(totalRepayment),
                "totalInterest", round(totalInterest));
    }

    private double round(double amount) {
        return Math.round(amount * 100.0) / 100.0;
    }
}
