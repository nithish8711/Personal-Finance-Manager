package com.backend.personal_finance_app.model;

import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.math.BigDecimal;
import java.time.Instant;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Document(collection = "transactions")
public class Transaction {
    @Id
    private String id;

    private String userId; // Reference to User

    private String type; // "INCOME" or "EXPENSE"
    private String category; // e.g. Food, Salary, Rent
    private BigDecimal amount;
    private String description;

    private Instant createdAt;
}
