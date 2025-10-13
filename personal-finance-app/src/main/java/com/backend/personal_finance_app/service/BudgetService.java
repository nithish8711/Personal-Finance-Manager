package com.backend.personal_finance_app.service;

import com.backend.personal_finance_app.model.Budget;
import com.backend.personal_finance_app.repository.BudgetRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;

@Service
@RequiredArgsConstructor
public class BudgetService {

    private final BudgetRepository budgetRepository;

    private final DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM");

    // Set or update budget
    public Budget setBudget(String userId, String category, BigDecimal limitAmount) {
        String currentMonth = LocalDate.now().format(formatter);

        Budget budget = budgetRepository.findByUserIdAndMonthAndCategory(userId, currentMonth, category)
                .orElse(Budget.builder()
                        .userId(userId)
                        .month(currentMonth)
                        .category(category)
                        .spentAmount(BigDecimal.ZERO)
                        .exceeded(false)
                        .build());

        budget.setLimitAmount(limitAmount);
        budgetRepository.save(budget);

        return budget;
    }

    // Get all budgets for user
    public List<Budget> getBudgets(String userId) {
        return budgetRepository.findByUserId(userId);
    }

    // Update spent amount when an expense is added
    public void updateSpentAmount(String userId, String category, BigDecimal amount) {
        String currentMonth = LocalDate.now().format(formatter);

        Budget budget = budgetRepository.findByUserIdAndMonthAndCategory(userId, currentMonth, category)
                .orElse(Budget.builder()
                        .userId(userId)
                        .month(currentMonth)
                        .category(category)
                        .spentAmount(BigDecimal.ZERO)
                        .limitAmount(BigDecimal.ZERO)
                        .exceeded(false)
                        .build());

        budget.setSpentAmount(budget.getSpentAmount().add(amount));
        budget.setExceeded(budget.getLimitAmount().compareTo(budget.getSpentAmount()) < 0);

        budgetRepository.save(budget);
    }

    // Update spent amount when an expense is deleted
    public void updateSpentAmountOnDelete(String userId, String category, BigDecimal amount) {
        String currentMonth = LocalDate.now().format(formatter);

        Budget budget = budgetRepository.findByUserIdAndMonthAndCategory(userId, currentMonth, category)
                .orElse(null);

        if (budget != null) {
            BigDecimal newSpent = budget.getSpentAmount().subtract(amount);
            if (newSpent.compareTo(BigDecimal.ZERO) < 0) newSpent = BigDecimal.ZERO;

            budget.setSpentAmount(newSpent);
            budget.setExceeded(budget.getLimitAmount().compareTo(newSpent) < 0);

            budgetRepository.save(budget);
        }
    }
}
