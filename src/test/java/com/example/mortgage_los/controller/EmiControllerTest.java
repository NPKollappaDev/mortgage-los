
package com.example.mortgage_los.controller;

import com.example.mortgage_los.service.EmiCalculator;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(EmiController.class)
class EmiControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private EmiCalculator emiCalculator;

    @Test
    void calculatesEmiSuccessfully() throws Exception {
        when(emiCalculator.calculateEMI(2000000, 7.5, 20))
                .thenReturn(16111.86);

        mockMvc.perform(get("/api/emi/calculate")
                        .param("principal", "2000000")
                        .param("annualInterestRate", "7.5")
                        .param("termInYears", "20"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.monthlyEMI").value(16111.86))
                .andExpect(jsonPath("$.totalRepayment").value(3866846.4))
                .andExpect(jsonPath("$.totalInterest").value(1866846.4));
    }

    @Test
    void rejectsNegativeInterestRate() throws Exception {
        mockMvc.perform(get("/api/emi/calculate")
                        .param("principal", "2000000")
                        .param("annualInterestRate", "-1")
                        .param("termInYears", "20"))
                .andExpect(status().isBadRequest());
    }

    @Test
    void rejectsZeroPrincipal() throws Exception {
        mockMvc.perform(get("/api/emi/calculate")
                        .param("principal", "0")
                        .param("annualInterestRate", "7.5")
                        .param("termInYears", "20"))
                .andExpect(status().isBadRequest());
    }
}
