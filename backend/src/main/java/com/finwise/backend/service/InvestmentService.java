
package com.finwise.backend.service;

import com.finwise.backend.dto.CreateInvestmentRequest;
import com.finwise.backend.entity.Investment;
import com.finwise.backend.entity.InvestmentOperation;
import com.finwise.backend.repository.AccountRepository;
import com.finwise.backend.repository.InvestmentRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@SuppressWarnings("unused")
@Service
public class InvestmentService {

    private final InvestmentRepository investmentRepository;
    private final AccountRepository accountRepository;
    private final InvestmentOperationService operationService;

    public InvestmentService(
            InvestmentRepository investmentRepository,
            AccountRepository accountRepository,
            InvestmentOperationService operationService) {

        this.investmentRepository = investmentRepository;
        this.accountRepository = accountRepository;
        this.operationService = operationService;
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

    @Transactional
    public Investment save(
            CreateInvestmentRequest request,
            UUID userId) {

        if (request == null) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Os dados do investimento são obrigatórios."
            );
        }

        if (request.getAssetName() == null ||
                request.getAssetName().isBlank() ||
                request.getAssetType() == null ||
                request.getAssetType().isBlank() ||
                request.getCurrency() == null ||
                request.getCurrency().isBlank()) {

            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Nome, tipo e moeda do investimento são obrigatórios."
            );
        }

        if (request.getAccountId() != null &&
                !accountRepository.findByIdAndUserId(
                        request.getAccountId(),
                        userId
                ).isPresent()) {

            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Conta inválida ou não pertence ao usuário."
            );
        }

        BigDecimal quantity = request.getQuantity();
        BigDecimal averagePrice = request.getAveragePrice();

        if (quantity == null || averagePrice == null ||
                quantity.compareTo(BigDecimal.ZERO) < 0 ||
                averagePrice.compareTo(BigDecimal.ZERO) < 0) {

            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Quantidade e preço médio devem ser informados e não podem ser negativos."
            );
        }

        boolean hasInitialPosition =
                quantity.compareTo(BigDecimal.ZERO) > 0;

        if (hasInitialPosition &&
                request.getInitialPositionDate() == null) {

            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Informe a data da posição inicial."
            );
        }

        if (hasInitialPosition &&
                averagePrice.compareTo(BigDecimal.ZERO) <= 0) {

            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "O preço médio deve ser maior que zero para uma posição inicial."
            );
        }

        Investment investment = new Investment();

        investment.setId(null);
        investment.setUserId(userId);
        investment.setAccountId(request.getAccountId());
        investment.setAssetName(request.getAssetName().trim());
        investment.setTicker(request.getTicker());
        investment.setAssetType(request.getAssetType().trim());
        investment.setQuantity(BigDecimal.ZERO);
        investment.setAveragePrice(BigDecimal.ZERO);
        investment.setCurrentPrice(request.getCurrentPrice());
        investment.setCurrency(request.getCurrency().trim().toUpperCase());

        Investment savedInvestment =
                investmentRepository.save(investment);

        if (hasInitialPosition) {

            InvestmentOperation initialOperation =
                    new InvestmentOperation();

            initialOperation.setInvestmentId(savedInvestment.getId());
            initialOperation.setOperationType("INITIAL_POSITION");
            initialOperation.setQuantity(quantity);
            initialOperation.setUnitPrice(averagePrice);
            initialOperation.setTotalAmount(
                    quantity.multiply(averagePrice)
            );
            initialOperation.setOperationDate(
                    request.getInitialPositionDate()
            );
            initialOperation.setNotes(
                    "Posição inicial registrada no cadastro do investimento."
            );

            operationService.save(initialOperation, userId);
        }

        return investmentRepository.findByIdAndUserId(
                savedInvestment.getId(),
                userId
        ).orElseThrow(() -> new ResponseStatusException(
                HttpStatus.INTERNAL_SERVER_ERROR,
                "Não foi possível recuperar o investimento cadastrado."
        ));
    }
}
