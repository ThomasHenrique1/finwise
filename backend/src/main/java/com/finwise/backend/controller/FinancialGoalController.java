
package com.finwise.backend.controller;

import com.finwise.backend.entity.FinancialGoal;
import com.finwise.backend.service.FinancialGoalService;
import org.springframework.http.ResponseEntity;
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

    @GetMapping("/user/{userId}")
    public ResponseEntity<List<FinancialGoal>> findByUserId(
            @PathVariable UUID userId) {

        return ResponseEntity.ok(
                financialGoalService.findByUserId(userId)
        );
    }

    @GetMapping("/user/{userId}/status/{status}")
    public ResponseEntity<List<FinancialGoal>> findByStatus(
            @PathVariable UUID userId,
            @PathVariable String status) {

        return ResponseEntity.ok(
                financialGoalService.findByUserIdAndStatus(
                        userId,
                        status
                )
        );
    }

    @GetMapping("/user/{userId}/status-not/{status}")
    public ResponseEntity<List<FinancialGoal>> findByStatusNot(
            @PathVariable UUID userId,
            @PathVariable String status) {

        return ResponseEntity.ok(
                financialGoalService.findByUserIdAndStatusNot(
                        userId,
                        status
                )
        );
    }

    @GetMapping("/{id}")
    public ResponseEntity<FinancialGoal> findById(
            @PathVariable UUID id) {

        return financialGoalService.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<FinancialGoal> create(
            @RequestBody FinancialGoal financialGoal) {

        FinancialGoal savedGoal =
                financialGoalService.save(financialGoal);

        return ResponseEntity.ok(savedGoal);
    }
}
