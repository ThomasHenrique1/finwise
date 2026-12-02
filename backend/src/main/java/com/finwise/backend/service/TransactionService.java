
package com.finwise.backend.service;

import com.finwise.backend.entity.Category;
import com.finwise.backend.entity.Transaction;
import com.finwise.backend.repository.AccountRepository;
import com.finwise.backend.repository.CategoryRepository;
import com.finwise.backend.repository.TransactionRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class TransactionService {

    private final TransactionRepository transactionRepository;
    private final AccountRepository accountRepository;
    private final CategoryRepository categoryRepository;

    public TransactionService(
            TransactionRepository transactionRepository,
            AccountRepository accountRepository,
            CategoryRepository categoryRepository) {

        this.transactionRepository = transactionRepository;
        this.accountRepository = accountRepository;
        this.categoryRepository = categoryRepository;
    }

    public List<Transaction> findByUserId(UUID userId) {
        return transactionRepository.findByUserId(userId);
    }

    public List<Transaction> findByUserIdAndAccountId(
            UUID userId,
            UUID accountId) {

        return transactionRepository.findByUserIdAndAccountId(
                userId,
                accountId
        );
    }

    public List<Transaction> findByUserIdAndTransactionType(
            UUID userId,
            String transactionType) {

        return transactionRepository.findByUserIdAndTransactionType(
                userId,
                transactionType
        );
    }

    public List<Transaction> findByPeriod(
            UUID userId,
            LocalDate startDate,
            LocalDate endDate) {

        return transactionRepository.findByUserIdAndTransactionDateBetween(
                userId,
                startDate,
                endDate
        );
    }

    public List<Transaction> findByAccountAndPeriod(
            UUID userId,
            UUID accountId,
            LocalDate startDate,
            LocalDate endDate) {

        return transactionRepository
                .findByUserIdAndAccountIdAndTransactionDateBetween(
                        userId,
                        accountId,
                        startDate,
                        endDate
                );
    }

    public Optional<Transaction> findByIdAndUserId(
            UUID id,
            UUID userId) {

        return transactionRepository.findByIdAndUserId(id, userId);
    }

    public Transaction save(Transaction transaction, UUID userId) {

        validateAccount(
                transaction.getAccountId(),
                userId
        );

        if (transaction.getDestinationAccountId() != null) {
            validateAccount(
                    transaction.getDestinationAccountId(),
                    userId
            );
        }

        if (transaction.getCategoryId() != null) {
            validateCategory(
                    transaction.getCategoryId(),
                    userId
            );
        }

        transaction.setId(null);
        transaction.setUserId(userId);

        return transactionRepository.save(transaction);
    }

    private void validateAccount(UUID accountId, UUID userId) {

        if (accountId == null ||
                !accountRepository.findByIdAndUserId(accountId, userId)
                        .isPresent()) {

            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Conta inválida ou não pertence ao usuário."
            );
        }
    }

    private void validateCategory(UUID categoryId, UUID userId) {

        Optional<Category> category =
                categoryRepository.findById(categoryId);

        if (category.isEmpty()) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Categoria não encontrada."
            );
        }

        UUID categoryUserId = category.get().getUserId();

        if (categoryUserId != null && !categoryUserId.equals(userId)) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Categoria não pertence ao usuário."
            );
        }
    }
}
