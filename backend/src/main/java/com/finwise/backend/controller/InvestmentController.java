
package com.finwise.backend.controller;

import com.finwise.backend.dto.CreateInvestmentRequest;
import com.finwise.backend.entity.Investment;
import com.finwise.backend.service.InvestmentService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/investments")
public class InvestmentController {

    private final InvestmentService investmentService;

    public InvestmentController(InvestmentService investmentService) {
        this.investmentService = investmentService;
    }

    @GetMapping
    public ResponseEntity<List<Investment>> findByUser(
            @AuthenticationPrincipal Jwt jwt) {

        UUID userId = UUID.fromString(jwt.getSubject());

        return ResponseEntity.ok(
                investmentService.findByUserId(userId)
        );
    }

    @GetMapping("/type/{assetType}")
    public ResponseEntity<List<Investment>> findByAssetType(
            @PathVariable String assetType,
            @AuthenticationPrincipal Jwt jwt) {

        UUID userId = UUID.fromString(jwt.getSubject());

        return ResponseEntity.ok(
                investmentService.findByUserIdAndAssetType(
                        userId,
                        assetType
                )
        );
    }

    @GetMapping("/account/{accountId}")
    public ResponseEntity<List<Investment>> findByAccount(
            @PathVariable UUID accountId,
            @AuthenticationPrincipal Jwt jwt) {

        UUID userId = UUID.fromString(jwt.getSubject());

        return ResponseEntity.ok(
                investmentService.findByUserIdAndAccountId(
                        userId,
                        accountId
                )
        );
    }

    @GetMapping("/ticker/{ticker}")
    public ResponseEntity<List<Investment>> findByTicker(
            @PathVariable String ticker,
            @AuthenticationPrincipal Jwt jwt) {

        UUID userId = UUID.fromString(jwt.getSubject());

        return ResponseEntity.ok(
                investmentService.findByUserIdAndTicker(
                        userId,
                        ticker
                )
        );
    }

    @GetMapping("/{id}")
    public ResponseEntity<Investment> findById(
            @PathVariable UUID id,
            @AuthenticationPrincipal Jwt jwt) {

        UUID userId = UUID.fromString(jwt.getSubject());

        return investmentService.findByIdAndUserId(id, userId)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Investment> create(
            @RequestBody CreateInvestmentRequest request,
            @AuthenticationPrincipal Jwt jwt) {

        UUID userId = UUID.fromString(jwt.getSubject());

        Investment savedInvestment =
                investmentService.save(request, userId);

        return ResponseEntity.ok(savedInvestment);
    }
}
