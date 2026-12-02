
package com.finwise.backend.service;

import com.finwise.backend.entity.Investment;
import com.finwise.backend.repository.AccountRepository;
import com.finwise.backend.repository.InvestmentRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class InvestmentService {

    private final InvestmentRepository investmentRepository;
    private final AccountRepository accountRepository;

    public InvestmentService(
            InvestmentRepository investmentRepository,
            AccountRepository accountRepository) {

        this.investmentRepository = investmentRepository;
        this.accountRepository = accountRepository;
    }

    public List<Investment> findByUserId(UUID userId) {
        return investmentRepository.findByUserId(userId);
    }

    public List<Investment> findByUserIdAndAssetType(
            UUID userId,
            String assetType) {

        return investmentRepository.findByUserIdAndAssetType(
                userId,
                assetType
        );
    }

    public List<Investment> findByUserIdAndAccountId(
            UUID userId,
            UUID accountId) {

        return investmentRepository.findByUserIdAndAccountId(
                userId,
                accountId
        );
    }

    public List<Investment> findByUserIdAndTicker(
            UUID userId,
            String ticker) {

        return investmentRepository.findByUserIdAndTicker(
                userId,
                ticker
        );
    }

    public Optional<Investment> findByIdAndUserId(
            UUID id,
            UUID userId) {

        return investmentRepository.findByIdAndUserId(id, userId);
    }

    public Investment save(Investment investment, UUID userId) {

        if (investment.getAccountId() != null &&
                !accountRepository.findByIdAndUserId(
                        investment.getAccountId(),
                        userId
                ).isPresent()) {

            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Conta inválida ou não pertence ao usuário."
            );
        }

        investment.setId(null);
        investment.setUserId(userId);

        return investmentRepository.save(investment);
    }
}
