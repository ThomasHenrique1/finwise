
package com.finwise.backend.service;

import com.finwise.backend.entity.Account;
import com.finwise.backend.repository.AccountRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class AccountService {

    private final AccountRepository accountRepository;

    public AccountService(AccountRepository accountRepository) {
        this.accountRepository = accountRepository;
    }

    public List<Account> findByUserId(UUID userId) {
        return accountRepository.findByUserId(userId);
    }

    public List<Account> findActiveByUserId(UUID userId) {
        return accountRepository.findByUserIdAndActiveTrue(userId);
    }

    public Optional<Account> findById(UUID id) {
        return accountRepository.findById(id);
    }

    public Account save(Account account) {
        return accountRepository.save(account);
    }

    public boolean existsById(UUID id) {
        return accountRepository.existsById(id);
    }
}
