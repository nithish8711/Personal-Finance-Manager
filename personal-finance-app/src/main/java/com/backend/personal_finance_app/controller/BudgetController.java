package com.backend.personal_finance_app.controller;

import com.backend.personal_finance_app.dto.BudgetRequest;
import com.backend.personal_finance_app.dto.BudgetResponse;
import com.backend.personal_finance_app.model.Budget;
import com.backend.personal_finance_app.service.BudgetService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;
import java.security.Principal;
import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/budget")
@RequiredArgsConstructor
public class BudgetController {

    private final BudgetService budgetService;

    // Set or update budget
    @PostMapping("/set")
    public ResponseEntity<BudgetResponse> setBudget(
            @RequestBody @Valid BudgetRequest request,
            Principal principal
    ) {
        String userId = principal.getName(); // Use username as ID for simplicity
        Budget budget = budgetService.setBudget(userId, request.getCategory(), request.getLimitAmount());

        BudgetResponse response = mapToResponse(budget);
        return ResponseEntity.ok(response);
    }

    // Get all budgets for logged-in user
    @GetMapping
    public ResponseEntity<List<BudgetResponse>> getBudgets(Principal principal) {
        String userId = principal.getName();
        List<Budget> budgets = budgetService.getBudgets(userId);

        List<BudgetResponse> responseList = budgets.stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());

        return ResponseEntity.ok(responseList);
    }

    // Utility to convert Budget -> BudgetResponse
    private BudgetResponse mapToResponse(Budget budget) {
        return BudgetResponse.builder()
                .category(budget.getCategory())
                .limitAmount(budget.getLimitAmount())
                .spentAmount(budget.getSpentAmount())
                .month(budget.getMonth().toString()) 
                .exceeded(budget.isExceeded())
                .build();
    }
}
