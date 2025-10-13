package com.backend.personal_finance_app.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import java.math.BigDecimal;
import java.time.Instant;

@Data
@AllArgsConstructor
public class TransactionResponse {
    private String id;
    private String type;
    private String category;
    private BigDecimal amount;
    private String description;
    private Instant createdAt;
}
