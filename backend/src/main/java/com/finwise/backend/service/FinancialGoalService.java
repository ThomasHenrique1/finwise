
package com.finwise.backend.service;

import com.finwise.backend.entity.FinancialGoal;
import com.finwise.backend.repository.FinancialGoalRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class FinancialGoalService {

    private final FinancialGoalRepository financialGoalRepository;

    public FinancialGoalService(
            FinancialGoalRepository financialGoalRepository) {
        this.financialGoalRepository = financialGoalRepository;
    }

    public List<FinancialGoal> findByUserId(UUID userId) {
        return financialGoalRepository.findByUserId(userId);
    }

    public List<FinancialGoal> findByUserIdAndStatus(
            UUID userId,
            String status) {

        return financialGoalRepository.findByUserIdAndStatus(
                userId,
                status
        );
    }

    public List<FinancialGoal> findByUserIdAndStatusNot(
            UUID userId,
            String status) {

        return financialGoalRepository.findByUserIdAndStatusNot(
                userId,
                status
        );
    }

    public Optional<FinancialGoal> findByIdAndUserId(
            UUID id,
            UUID userId) {

        return financialGoalRepository.findByIdAndUserId(
                id,
                userId
        );
    }

    public FinancialGoal save(
            FinancialGoal financialGoal,
            UUID userId) {

        financialGoal.setId(null);
        financialGoal.setUserId(userId);

        return financialGoalRepository.save(financialGoal);
    }
}
