package com.backend.personal_finance_app.dto;

import lombok.Data;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotNull;
import java.math.BigDecimal;

@Data
public class BudgetRequest {

    private String category; // optional

    @NotNull(message = "Limit amount is required")
    @DecimalMin(value = "0.0", inclusive = false, message = "Limit must be > 0")
    private BigDecimal limitAmount;
}
