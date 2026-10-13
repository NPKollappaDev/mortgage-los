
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

        if (principal <= 0 || annualInterestRate < 0 || termInYears <= 0) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Principal and term must be positive; interest rate cannot be negative");
        }

        double emi = emiCalculator.calculateEMI(
                principal, annualInterestRate, termInYears);

        return Map.of(
                "principal", principal,
                "annualInterestRate", annualInterestRate,
                "termInYears", termInYears,
                "monthlyEMI", Math.round(emi * 100.0) / 100.0);
    }
}
