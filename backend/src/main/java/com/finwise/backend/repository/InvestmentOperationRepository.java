
package com.finwise.backend.repository;

import com.finwise.backend.entity.InvestmentOperation;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface InvestmentOperationRepository
        extends JpaRepository<InvestmentOperation, UUID> {

    List<InvestmentOperation> findByUserId(UUID userId);

    List<InvestmentOperation> findByUserIdAndInvestmentId(
            UUID userId,
            UUID investmentId
    );

    List<InvestmentOperation> findByUserIdAndOperationType(
            UUID userId,
            String operationType
    );

    List<InvestmentOperation> findByUserIdAndOperationDateBetween(
            UUID userId,
            LocalDate startDate,
            LocalDate endDate
    );

    Optional<InvestmentOperation> findByIdAndUserId(
            UUID id,
            UUID userId
    );
}
