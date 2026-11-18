
package com.finwise.backend.controller;

import com.finwise.backend.entity.Transaction;
import com.finwise.backend.service.TransactionService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/transactions")
public class TransactionController {

    private final TransactionService transactionService;

    public TransactionController(TransactionService transactionService) {
        this.transactionService = transactionService;
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<List<Transaction>> findByUserId(
            @PathVariable UUID userId) {

        return ResponseEntity.ok(
                transactionService.findByUserId(userId)
        );
    }

    @GetMapping("/user/{userId}/account/{accountId}")
    public ResponseEntity<List<Transaction>> findByAccount(
            @PathVariable UUID userId,
            @PathVariable UUID accountId) {

        return ResponseEntity.ok(
                transactionService.findByUserIdAndAccountId(
                        userId,
                        accountId
                )
        );
    }

    @GetMapping("/user/{userId}/type/{transactionType}")
    public ResponseEntity<List<Transaction>> findByType(
            @PathVariable UUID userId,
            @PathVariable String transactionType) {

        return ResponseEntity.ok(
                transactionService.findByUserIdAndTransactionType(
                        userId,
                        transactionType
                )
        );
    }

    @GetMapping("/user/{userId}/period")
    public ResponseEntity<List<Transaction>> findByPeriod(
            @PathVariable UUID userId,
            @RequestParam LocalDate startDate,
            @RequestParam LocalDate endDate) {

        return ResponseEntity.ok(
                transactionService.findByPeriod(
                        userId,
                        startDate,
                        endDate
                )
        );
    }

    @GetMapping("/user/{userId}/account/{accountId}/period")
    public ResponseEntity<List<Transaction>> findByAccountAndPeriod(
            @PathVariable UUID userId,
            @PathVariable UUID accountId,
            @RequestParam LocalDate startDate,
            @RequestParam LocalDate endDate) {

        return ResponseEntity.ok(
                transactionService.findByAccountAndPeriod(
                        userId,
                        accountId,
                        startDate,
                        endDate
                )
        );
    }

    @GetMapping("/{id}")
    public ResponseEntity<Transaction> findById(
            @PathVariable UUID id) {

        return transactionService.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Transaction> create(
            @RequestBody Transaction transaction) {

        Transaction savedTransaction = transactionService.save(transaction);

        return ResponseEntity.ok(savedTransaction);
    }
}
