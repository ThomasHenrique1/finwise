
package com.finwise.backend.service;

import com.finwise.backend.entity.Investment;
import com.finwise.backend.entity.InvestmentOperation;
import com.finwise.backend.repository.InvestmentOperationRepository;
import com.finwise.backend.repository.InvestmentRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class InvestmentOperationService {

    private final InvestmentOperationRepository operationRepository;
    private final InvestmentRepository investmentRepository;

    public InvestmentOperationService(
            InvestmentOperationRepository operationRepository,
            InvestmentRepository investmentRepository) {

        this.operationRepository = operationRepository;
        this.investmentRepository = investmentRepository;
    }

    public List<InvestmentOperation> findByUserId(UUID userId) {
        return operationRepository.findByUserId(userId);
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

    public Optional<InvestmentOperation> findByIdAndUserId(
            UUID id,
            UUID userId) {

        return operationRepository.findByIdAndUserId(id, userId);
    }

    public InvestmentOperation save(
            InvestmentOperation operation,
            UUID userId) {

        Optional<Investment> investment =
                investmentRepository.findByIdAndUserId(
                        operation.getInvestmentId(),
                        userId
                );

        if (investment.isEmpty()) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Investimento inválido ou não pertence ao usuário."
            );
        }

        operation.setId(null);
        operation.setUserId(userId);

        return operationRepository.save(operation);
    }
}
