
package com.finwise.backend.controller;

import com.finwise.backend.entity.FinancialGoal;
import com.finwise.backend.service.FinancialGoalService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/financial-goals")
public class FinancialGoalController {

    private final FinancialGoalService financialGoalService;

    public FinancialGoalController(
            FinancialGoalService financialGoalService) {
        this.financialGoalService = financialGoalService;
    }

    @GetMapping
    public ResponseEntity<List<FinancialGoal>> findByUserId(
            @AuthenticationPrincipal Jwt jwt) {

        UUID userId = UUID.fromString(jwt.getSubject());

        return ResponseEntity.ok(
                financialGoalService.findByUserId(userId)
        );
    }

    @GetMapping("/status/{status}")
    public ResponseEntity<List<FinancialGoal>> findByStatus(
            @PathVariable String status,
            @AuthenticationPrincipal Jwt jwt) {

        UUID userId = UUID.fromString(jwt.getSubject());

        return ResponseEntity.ok(
                financialGoalService.findByUserIdAndStatus(
                        userId,
                        status
                )
        );
    }

    @GetMapping("/status-not/{status}")
    public ResponseEntity<List<FinancialGoal>> findByStatusNot(
            @PathVariable String status,
            @AuthenticationPrincipal Jwt jwt) {

        UUID userId = UUID.fromString(jwt.getSubject());

        return ResponseEntity.ok(
                financialGoalService.findByUserIdAndStatusNot(
                        userId,
                        status
                )
        );
    }

    @GetMapping("/{id}")
    public ResponseEntity<FinancialGoal> findById(
            @PathVariable UUID id,
            @AuthenticationPrincipal Jwt jwt) {

        UUID userId = UUID.fromString(jwt.getSubject());

        return financialGoalService.findByIdAndUserId(id, userId)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<FinancialGoal> create(
            @RequestBody FinancialGoal financialGoal,
            @AuthenticationPrincipal Jwt jwt) {

        UUID userId = UUID.fromString(jwt.getSubject());

        FinancialGoal savedGoal =
                financialGoalService.save(financialGoal, userId);

        return ResponseEntity.ok(savedGoal);
    }
}
