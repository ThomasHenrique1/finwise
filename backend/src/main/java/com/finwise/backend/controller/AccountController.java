
package com.finwise.backend.controller;

import com.finwise.backend.entity.Account;
import com.finwise.backend.service.AccountService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/accounts")
public class AccountController {

    private final AccountService accountService;

    public AccountController(AccountService accountService) {
        this.accountService = accountService;
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<List<Account>> findByUserId(
            @PathVariable UUID userId) {

        return ResponseEntity.ok(
                accountService.findByUserId(userId)
        );
    }

    @GetMapping("/user/{userId}/active")
    public ResponseEntity<List<Account>> findActiveByUserId(
            @PathVariable UUID userId) {

        return ResponseEntity.ok(
                accountService.findActiveByUserId(userId)
        );
    }

    @GetMapping("/{id}")
    public ResponseEntity<Account> findById(
            @PathVariable UUID id) {

        return accountService.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Account> create(
            @RequestBody Account account) {

        Account savedAccount = accountService.save(account);

        return ResponseEntity.ok(savedAccount);
    }
}
