package com.backend.personal_finance_app.dto;

import lombok.Data;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.math.BigDecimal;

@Data
public class TransactionRequest {

    @NotBlank(message = "Transaction type is required")
    private String type; // "income" or "expense"

    private String category; // optional for income

    @NotNull(message = "Amount is required")
    @DecimalMin(value = "0.0", inclusive = false, message = "Amount must be > 0")
    private BigDecimal amount;

    private String description; // optional
}
