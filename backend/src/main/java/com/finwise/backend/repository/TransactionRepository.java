
package com.finwise.backend.repository;

import com.finwise.backend.entity.Transaction;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface TransactionRepository extends JpaRepository<Transaction, UUID> {

    List<Transaction> findByUserId(UUID userId);

    List<Transaction> findByUserIdAndAccountId(
            UUID userId,
            UUID accountId
    );

    List<Transaction> findByUserIdAndTransactionType(
            UUID userId,
            String transactionType
    );

    List<Transaction> findByUserIdAndTransactionDateBetween(
            UUID userId,
            LocalDate startDate,
            LocalDate endDate
    );

    List<Transaction> findByUserIdAndAccountIdAndTransactionDateBetween(
            UUID userId,
            UUID accountId,
            LocalDate startDate,
            LocalDate endDate
    );

    Optional<Transaction> findByIdAndUserId(UUID id, UUID userId);
}
