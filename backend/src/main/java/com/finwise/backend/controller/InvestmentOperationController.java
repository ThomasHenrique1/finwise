
package com.finwise.backend.controller;

import com.finwise.backend.entity.InvestmentOperation;
import com.finwise.backend.service.InvestmentOperationService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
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

    @GetMapping
    public ResponseEntity<List<InvestmentOperation>> findByUser(
            @AuthenticationPrincipal Jwt jwt) {

        UUID userId = UUID.fromString(jwt.getSubject());

        return ResponseEntity.ok(
                operationService.findByUserId(userId)
        );
    }

    @GetMapping("/investment/{investmentId}")
    public ResponseEntity<List<InvestmentOperation>> findByInvestment(
            @PathVariable UUID investmentId,
            @AuthenticationPrincipal Jwt jwt) {

        UUID userId = UUID.fromString(jwt.getSubject());

        return ResponseEntity.ok(
                operationService.findByUserIdAndInvestmentId(
                        userId,
                        investmentId
                )
        );
    }

    @GetMapping("/type/{operationType}")
    public ResponseEntity<List<InvestmentOperation>> findByOperationType(
            @PathVariable String operationType,
            @AuthenticationPrincipal Jwt jwt) {

        UUID userId = UUID.fromString(jwt.getSubject());

        return ResponseEntity.ok(
                operationService.findByUserIdAndOperationType(
                        userId,
                        operationType
                )
        );
    }

    @GetMapping("/period")
    public ResponseEntity<List<InvestmentOperation>> findByPeriod(
            @RequestParam LocalDate startDate,
            @RequestParam LocalDate endDate,
            @AuthenticationPrincipal Jwt jwt) {

        UUID userId = UUID.fromString(jwt.getSubject());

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
            @RequestBody InvestmentOperation operation,
            @AuthenticationPrincipal Jwt jwt) {

        UUID userId = UUID.fromString(jwt.getSubject());

        InvestmentOperation savedOperation =
                operationService.save(operation, userId);

        return ResponseEntity.ok(savedOperation);
    }
}
