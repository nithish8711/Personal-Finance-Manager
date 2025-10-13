package com.backend.personal_finance_app.model;

import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.math.BigDecimal;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Document(collection = "budgets")
public class Budget {

    @Id
    private String id;

    private String userId;

    private String category;

    private String month; // must match builder call

    private BigDecimal limitAmount = BigDecimal.ZERO;

    private BigDecimal spentAmount = BigDecimal.ZERO;

    private boolean exceeded = false;
}
