package co.com.bankinc.card.management.modules.card.usecase;

import co.com.bankinc.card.management.crosscutting.domain.dtos.CardDto;

import java.math.BigDecimal;

/**
 * Use case interface for card operations.
 */
public interface CardUseCase {

    String generateCardNumber(String productId);

    CardDto enrollCard(String cardId);

    CardDto blockCard(String cardId);

    CardDto rechargeBalance(String cardId, BigDecimal balance);

    CardDto restBalance(String cardId, BigDecimal balance);
    CardDto getBalance(String cardId);
}
