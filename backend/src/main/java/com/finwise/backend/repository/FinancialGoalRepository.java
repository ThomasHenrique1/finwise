
package com.finwise.backend.repository;

import com.finwise.backend.entity.FinancialGoal;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface FinancialGoalRepository
        extends JpaRepository<FinancialGoal, UUID> {

    List<FinancialGoal> findByUserId(UUID userId);

    List<FinancialGoal> findByUserIdAndStatus(
            UUID userId,
            String status
    );

    List<FinancialGoal> findByUserIdAndStatusNot(
            UUID userId,
            String status
    );

    Optional<FinancialGoal> findByIdAndUserId(
            UUID id,
            UUID userId
    );
}
