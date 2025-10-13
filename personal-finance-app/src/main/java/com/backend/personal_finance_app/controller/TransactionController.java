package com.backend.personal_finance_app.controller;

import com.backend.personal_finance_app.dto.TransactionRequest;
import com.backend.personal_finance_app.model.Transaction;
import com.backend.personal_finance_app.service.TransactionService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;
import java.security.Principal;
import java.util.List;

@RestController
@RequestMapping("/api/transaction")
@RequiredArgsConstructor
public class TransactionController {

    private final TransactionService transactionService;

    // Create transaction
    @PostMapping("/create")
    public ResponseEntity<Transaction> createTransaction(
            @RequestBody @Valid TransactionRequest request,
            Principal principal
    ) {
        String userId = principal.getName();
        return ResponseEntity.ok(transactionService.createTransaction(userId, request));
    }

    // Get all transactions for logged-in user
    @GetMapping
    public ResponseEntity<List<Transaction>> getUserTransactions(Principal principal) {
        String userId = principal.getName();
        return ResponseEntity.ok(transactionService.getUserTransactions(userId));
    }

    // Admin: Get all transactions
    @GetMapping("/all")
    public ResponseEntity<List<Transaction>> getAllTransactions() {
        return ResponseEntity.ok(transactionService.getAllTransactions());
    }

    // Delete transaction
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteTransaction(
            @PathVariable("id") String transactionId,
            Principal principal,
            @RequestParam(defaultValue = "false") boolean admin
    ) {
        String userId = principal.getName();
        transactionService.deleteTransaction(transactionId, userId, admin);
        return ResponseEntity.ok("Transaction deleted successfully");
    }
}
