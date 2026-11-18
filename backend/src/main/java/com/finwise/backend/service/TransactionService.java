
package com.finwise.backend.service;

import com.finwise.backend.entity.Transaction;
import com.finwise.backend.repository.TransactionRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class TransactionService {

    private final TransactionRepository transactionRepository;

    public TransactionService(TransactionRepository transactionRepository) {
        this.transactionRepository = transactionRepository;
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

    public Optional<Transaction> findById(UUID id) {
        return transactionRepository.findById(id);
    }

    public Transaction save(Transaction transaction) {
        return transactionRepository.save(transaction);
    }

    public boolean existsById(UUID id) {
        return transactionRepository.existsById(id);
    }
}
