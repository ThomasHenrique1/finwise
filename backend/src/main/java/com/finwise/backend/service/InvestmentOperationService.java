
package com.finwise.backend.service;

import com.finwise.backend.entity.InvestmentOperation;
import com.finwise.backend.repository.InvestmentOperationRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class InvestmentOperationService {

    private final InvestmentOperationRepository operationRepository;

    public InvestmentOperationService(
            InvestmentOperationRepository operationRepository) {
        this.operationRepository = operationRepository;
    }

    public List<InvestmentOperation> findByUserId(UUID userId) {
        return operationRepository.findByUserId(userId);
    }

    public List<InvestmentOperation> findByInvestmentId(
            UUID investmentId) {

        return operationRepository.findByInvestmentId(investmentId);
    }

    public List<InvestmentOperation> findByUserIdAndInvestmentId(
            UUID userId,
            UUID investmentId) {

        return operationRepository.findByUserIdAndInvestmentId(
                userId,
                investmentId
        );
    }

    public List<InvestmentOperation> findByUserIdAndOperationType(
            UUID userId,
            String operationType) {

        return operationRepository.findByUserIdAndOperationType(
                userId,
                operationType
        );
    }

    public List<InvestmentOperation> findByPeriod(
            UUID userId,
            LocalDate startDate,
            LocalDate endDate) {

        return operationRepository.findByUserIdAndOperationDateBetween(
                userId,
                startDate,
                endDate
        );
    }

    public Optional<InvestmentOperation> findById(UUID id) {
        return operationRepository.findById(id);
    }

    public InvestmentOperation save(InvestmentOperation operation) {
        return operationRepository.save(operation);
    }

    public boolean existsById(UUID id) {
        return operationRepository.existsById(id);
    }
}
