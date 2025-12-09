package co.com.bankinc.card.management.crosscutting.utils;

import co.com.bankinc.card.management.crosscutting.domain.constants.ExceptionConstants;
import co.com.bankinc.card.management.crosscutting.domain.dtos.CardDto;
import co.com.bankinc.card.management.crosscutting.domain.exceptions.BusinessException;
import co.com.bankinc.card.management.crosscutting.domain.exceptions.InvalidDataException;

import java.math.BigDecimal;
import java.time.LocalDate;


public final class ValidationUtil {

    private ValidationUtil() {
    }

    public static void validateProductId(String productId) {
        if (productId == null || productId.length() != 6 || !productId.matches("\\d{6}")) {
            throw new InvalidDataException(ExceptionConstants.INVALID_PRODUCT_ID);
        }
    }

    public static void validateAmount(BigDecimal amount) {
        if (amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new InvalidDataException(ExceptionConstants.INVALID_AMOUNT);
        }
    }

    public static void validateCardActive(CardDto card) {
        if (!card.isActive()) {
            throw new BusinessException(ExceptionConstants.CARD_NOT_ACTIVE);
        }
    }

    public static void validateCardNotBlocked(CardDto card) {
        if (card.isBlocked()) {
            throw new BusinessException(ExceptionConstants.CARD_BLOCKED);
        }
    }

    public static void validateCardNotExpired(CardDto card) {
        if (card.getExpirationDate().isBefore(LocalDate.now())) {
            throw new BusinessException(ExceptionConstants.CARD_EXPIRED);
        }
    }

    public static void validateSufficientBalance(CardDto card, BigDecimal amount) {
        if (card.getBalance().compareTo(amount) < 0) {
            throw new BusinessException(ExceptionConstants.INSUFFICIENT_BALANCE);
        }
    }

    public static void validateCardNotActive(CardDto card) {
        if (card.isActive()) {
            throw new BusinessException(ExceptionConstants.CARD_ALREADY_ACTIVE);
        }
    }
}
