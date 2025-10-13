package com.backend.personal_finance_app.dto;

import lombok.Builder;
import lombok.Data;

import java.math.BigDecimal;

@Data
@Builder
public class BudgetResponse {
    private String category;
    private BigDecimal limitAmount;
    private BigDecimal spentAmount;
    private String month; // Changed from YearMonth to String
    private boolean exceeded;
}
