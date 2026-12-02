
package com.finwise.backend.controller;

import com.finwise.backend.entity.Transaction;
import com.finwise.backend.service.TransactionService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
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

    @GetMapping
    public ResponseEntity<List<Transaction>> findByUser(
            @AuthenticationPrincipal Jwt jwt) {

        UUID userId = UUID.fromString(jwt.getSubject());

        return ResponseEntity.ok(
                transactionService.findByUserId(userId)
        );
    }

    @GetMapping("/account/{accountId}")
    public ResponseEntity<List<Transaction>> findByAccount(
            @PathVariable UUID accountId,
            @AuthenticationPrincipal Jwt jwt) {

        UUID userId = UUID.fromString(jwt.getSubject());

        return ResponseEntity.ok(
                transactionService.findByUserIdAndAccountId(
                        userId,
                        accountId
                )
        );
    }

    @GetMapping("/type/{transactionType}")
    public ResponseEntity<List<Transaction>> findByType(
            @PathVariable String transactionType,
            @AuthenticationPrincipal Jwt jwt) {

        UUID userId = UUID.fromString(jwt.getSubject());

        return ResponseEntity.ok(
                transactionService.findByUserIdAndTransactionType(
                        userId,
                        transactionType
                )
        );
    }

    @GetMapping("/period")
    public ResponseEntity<List<Transaction>> findByPeriod(
            @RequestParam LocalDate startDate,
            @RequestParam LocalDate endDate,
            @AuthenticationPrincipal Jwt jwt) {

        UUID userId = UUID.fromString(jwt.getSubject());

        return ResponseEntity.ok(
                transactionService.findByPeriod(
                        userId,
                        startDate,
                        endDate
                )
        );
    }

    @GetMapping("/account/{accountId}/period")
    public ResponseEntity<List<Transaction>> findByAccountAndPeriod(
            @PathVariable UUID accountId,
            @RequestParam LocalDate startDate,
            @RequestParam LocalDate endDate,
            @AuthenticationPrincipal Jwt jwt) {

        UUID userId = UUID.fromString(jwt.getSubject());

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
            @PathVariable UUID id,
            @AuthenticationPrincipal Jwt jwt) {

        UUID userId = UUID.fromString(jwt.getSubject());

        return transactionService.findByIdAndUserId(id, userId)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Transaction> create(
            @RequestBody Transaction transaction,
            @AuthenticationPrincipal Jwt jwt) {

        UUID userId = UUID.fromString(jwt.getSubject());

        Transaction savedTransaction =
                transactionService.save(transaction, userId);

        return ResponseEntity.ok(savedTransaction);
    }
}
