package com.backend.personal_finance_app.repository;

import com.backend.personal_finance_app.model.Budget;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;
import java.util.Optional;

public interface BudgetRepository extends MongoRepository<Budget, String> {

    // Find budgets by userId
    List<Budget> findByUserId(String userId);

    // Find a single budget by userId + month + category
    Optional<Budget> findByUserIdAndMonthAndCategory(String userId, String month, String category);
}
