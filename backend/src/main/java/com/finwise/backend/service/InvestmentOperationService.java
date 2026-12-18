
package com.finwise.backend.service;

import com.finwise.backend.entity.Investment;
import com.finwise.backend.entity.InvestmentOperation;
import com.finwise.backend.repository.InvestmentOperationRepository;
import com.finwise.backend.repository.InvestmentRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.util.List;
import java.util.Locale;
import java.util.Optional;
import java.util.Set;
import java.util.UUID;

@Service
public class InvestmentOperationService {

    private static final int CALCULATION_SCALE = 8;

    private static final Set<String> ALLOWED_OPERATION_TYPES = Set.of(
            "INITIAL_POSITION",
            "BUY",
            "SELL",
            "DIVIDEND",
            "INTEREST",
            "FEE"
    );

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

    @Transactional
    public InvestmentOperation save(
            InvestmentOperation operation,
            UUID userId) {

        Investment investment = investmentRepository
                .findByIdAndUserId(
                        operation.getInvestmentId(),
                        userId
                )
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.BAD_REQUEST,
                        "Investimento inválido ou não pertence ao usuário."
                ));

        validateOperation(operation);

        operation.setId(null);
        operation.setUserId(userId);

        InvestmentOperation savedOperation =
                operationRepository.save(operation);

        recalculateInvestment(investment, userId);

        return savedOperation;
    }

    private void validateOperation(InvestmentOperation operation) {

        if (operation.getOperationType() == null ||
                operation.getOperationType().isBlank()) {

            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "O tipo da operação é obrigatório."
            );
        }

        String operationType = operation.getOperationType()
                .trim()
                .toUpperCase(Locale.ROOT);

        if (!ALLOWED_OPERATION_TYPES.contains(operationType)) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Tipo de operação inválido."
            );
        }

        operation.setOperationType(operationType);

        if (operation.getOperationDate() == null) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "A data da operação é obrigatória."
            );
        }

        if (operation.getQuantity() == null ||
                operation.getUnitPrice() == null ||
                operation.getTotalAmount() == null) {

            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Quantidade, preço unitário e valor total são obrigatórios."
            );
        }

        if (operation.getQuantity().compareTo(BigDecimal.ZERO) < 0 ||
                operation.getUnitPrice().compareTo(BigDecimal.ZERO) < 0 ||
                operation.getTotalAmount().compareTo(BigDecimal.ZERO) < 0) {

            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Os valores da operação não podem ser negativos."
            );
        }

        if (requiresQuantity(operationType) &&
                operation.getQuantity().compareTo(BigDecimal.ZERO) <= 0) {

            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "A quantidade deve ser maior que zero."
            );
        }
    }

    private boolean requiresQuantity(String operationType) {
        return operationType.equals("INITIAL_POSITION") ||
                operationType.equals("BUY") ||
                operationType.equals("SELL");
    }

    private void recalculateInvestment(
            Investment investment,
            UUID userId) {

         List<InvestmentOperation> operations =
            operationRepository.findOperationsChronologically(
                userId,
                investment.getId()
            );

        BigDecimal quantity = BigDecimal.ZERO;
        BigDecimal averagePrice = BigDecimal.ZERO;

        boolean initialPositionFound = false;
        boolean positionOperationFound = false;

        for (InvestmentOperation operation : operations) {

            String operationType = operation.getOperationType();

            switch (operationType) {

                case "INITIAL_POSITION":

                    if (initialPositionFound || positionOperationFound) {
                        throw new ResponseStatusException(
                                HttpStatus.BAD_REQUEST,
                                "A posição inicial deve existir apenas uma vez e preceder as compras e vendas."
                        );
                    }

                    initialPositionFound = true;

                    quantity = operation.getQuantity();
                    averagePrice = operation.getUnitPrice();

                    positionOperationFound = true;

                    break;

                case "BUY":

                    positionOperationFound = true;

                    BigDecimal newQuantity = quantity.add(
                            operation.getQuantity()
                    );

                    BigDecimal currentCost = quantity.multiply(
                            averagePrice
                    );

                    BigDecimal purchaseCost = operation.getQuantity()
                            .multiply(operation.getUnitPrice());

                    averagePrice = currentCost
                            .add(purchaseCost)
                            .divide(
                                    newQuantity,
                                    CALCULATION_SCALE,
                                    RoundingMode.HALF_UP
                            );

                    quantity = newQuantity;

                    break;

                case "SELL":

                    positionOperationFound = true;

                    if (operation.getQuantity().compareTo(quantity) > 0) {
                        throw new ResponseStatusException(
                                HttpStatus.BAD_REQUEST,
                                "Venda inválida: quantidade superior à posição disponível."
                        );
                    }

                    quantity = quantity.subtract(
                            operation.getQuantity()
                    );

                    if (quantity.compareTo(BigDecimal.ZERO) == 0) {
                        averagePrice = BigDecimal.ZERO;
                    }

                    break;

                case "DIVIDEND":
                case "INTEREST":
                case "FEE":

                    break;

                default:

                    throw new ResponseStatusException(
                            HttpStatus.BAD_REQUEST,
                            "Tipo de operação não reconhecido durante a sincronização."
                    );
            }
        }

        investment.setQuantity(quantity);
        investment.setAveragePrice(averagePrice);

        investmentRepository.save(investment);
    }
}
