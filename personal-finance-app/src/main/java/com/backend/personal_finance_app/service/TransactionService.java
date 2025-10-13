package com.backend.personal_finance_app.service;

import com.backend.personal_finance_app.dto.TransactionRequest;
import com.backend.personal_finance_app.model.Transaction;
import com.backend.personal_finance_app.repository.TransactionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.List;

@Service
@RequiredArgsConstructor
public class TransactionService {

    private final TransactionRepository transactionRepository;
    private final BudgetService budgetService; // Inject BudgetService

    // Create transaction
    public Transaction createTransaction(String userId, TransactionRequest request) {
        Transaction transaction = Transaction.builder()
                .userId(userId)
                .type(request.getType())
                .category(request.getCategory())
                .amount(request.getAmount())
                .description(request.getDescription())
                .createdAt(Instant.now())
                .build();

        Transaction saved = transactionRepository.save(transaction);

        // Update budget spentAmount if it's an expense
        if ("expense".equalsIgnoreCase(request.getType()) && request.getCategory() != null) {
            budgetService.updateSpentAmount(userId, request.getCategory(), request.getAmount());
        }

        return saved;
    }

    // Get user transactions
    public List<Transaction> getUserTransactions(String userId) {
        return transactionRepository.findByUserId(userId);
    }

    // Get all transactions (Admin)
    public List<Transaction> getAllTransactions() {
        return transactionRepository.findAll();
    }

    // Delete transaction
    public void deleteTransaction(String transactionId, String userId, boolean isAdmin) {
        Transaction transaction = transactionRepository.findById(transactionId)
                .orElseThrow(() -> new RuntimeException("Transaction not found"));

        if (!isAdmin && !transaction.getUserId().equals(userId)) {
            throw new RuntimeException("Unauthorized");
        }

        transactionRepository.deleteById(transactionId);

        // Update budget spentAmount if it was an expense
        if ("expense".equalsIgnoreCase(transaction.getType()) && transaction.getCategory() != null) {
            budgetService.updateSpentAmountOnDelete(userId, transaction.getCategory(), transaction.getAmount());
        }
    }
}
