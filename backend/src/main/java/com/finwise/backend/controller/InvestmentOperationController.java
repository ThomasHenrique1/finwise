
package com.finwise.backend.controller;

import com.finwise.backend.entity.InvestmentOperation;
import com.finwise.backend.service.InvestmentOperationService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/investment-operations")
public class InvestmentOperationController {

    private final InvestmentOperationService operationService;

    public InvestmentOperationController(
            InvestmentOperationService operationService) {
        this.operationService = operationService;
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<List<InvestmentOperation>> findByUserId(
            @PathVariable UUID userId) {

        return ResponseEntity.ok(
                operationService.findByUserId(userId)
        );
    }

    @GetMapping("/user/{userId}/investment/{investmentId}")
    public ResponseEntity<List<InvestmentOperation>> findByInvestment(
            @PathVariable UUID userId,
            @PathVariable UUID investmentId) {

        return ResponseEntity.ok(
                operationService.findByUserIdAndInvestmentId(
                        userId,
                        investmentId
                )
        );
    }

    @GetMapping("/user/{userId}/type/{operationType}")
    public ResponseEntity<List<InvestmentOperation>> findByOperationType(
            @PathVariable UUID userId,
            @PathVariable String operationType) {

        return ResponseEntity.ok(
                operationService.findByUserIdAndOperationType(
                        userId,
                        operationType
                )
        );
    }

    @GetMapping("/user/{userId}/period")
    public ResponseEntity<List<InvestmentOperation>> findByPeriod(
            @PathVariable UUID userId,
            @RequestParam LocalDate startDate,
            @RequestParam LocalDate endDate) {

        return ResponseEntity.ok(
                operationService.findByPeriod(
                        userId,
                        startDate,
                        endDate
                )
        );
    }

    @PostMapping
    public ResponseEntity<InvestmentOperation> create(
            @RequestBody InvestmentOperation operation) {

        InvestmentOperation savedOperation =
                operationService.save(operation);

        return ResponseEntity.ok(savedOperation);
    }
}
