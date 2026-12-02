
package com.finwise.backend.repository;

import com.finwise.backend.entity.Investment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface InvestmentRepository extends JpaRepository<Investment, UUID> {

    List<Investment> findByUserId(UUID userId);

    List<Investment> findByUserIdAndAssetType(
            UUID userId,
            String assetType
    );

    List<Investment> findByUserIdAndAccountId(
            UUID userId,
            UUID accountId
    );

    List<Investment> findByUserIdAndTicker(
            UUID userId,
            String ticker
    );

    Optional<Investment> findByIdAndUserId(UUID id, UUID userId);
}
