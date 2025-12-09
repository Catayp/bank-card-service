package co.com.bankinc.card.management.crosscutting.utils;

import co.com.bankinc.card.management.crosscutting.domain.dtos.CardDto;
import co.com.bankinc.card.management.crosscutting.domain.exceptions.BusinessException;
import co.com.bankinc.card.management.crosscutting.domain.exceptions.InvalidDataException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

class ValidationUtilTest {

    private CardDto activeCard;
    private CardDto inactiveCard;
    private CardDto blockedCard;
    private CardDto expiredCard;

    @BeforeEach
    void setUp() {
        activeCard = CardDto.builder()
                .cardId("1234567890123456")
                .active(true)
                .blocked(false)
                .expirationDate(LocalDate.now().plusYears(1))
                .balance(BigDecimal.valueOf(1000))
                .build();

        inactiveCard = CardDto.builder()
                .cardId("1234567890123456")
                .active(false)
                .blocked(false)
                .expirationDate(LocalDate.now().plusYears(1))
                .balance(BigDecimal.valueOf(1000))
                .build();

        blockedCard = CardDto.builder()
                .cardId("1234567890123456")
                .active(true)
                .blocked(true)
                .expirationDate(LocalDate.now().plusYears(1))
                .balance(BigDecimal.valueOf(1000))
                .build();

        expiredCard = CardDto.builder()
                .cardId("1234567890123456")
                .active(true)
                .blocked(false)
                .expirationDate(LocalDate.now().minusDays(1))
                .balance(BigDecimal.valueOf(1000))
                .build();
    }

    @Test
    void validateProductId_ValidProductId() {
        assertDoesNotThrow(() -> ValidationUtil.validateProductId("123456"));
        assertDoesNotThrow(() -> ValidationUtil.validateProductId("000000"));
        assertDoesNotThrow(() -> ValidationUtil.validateProductId("999999"));
    }

    @Test
    void validateProductId_InvalidProductId() {
        assertThrows(InvalidDataException.class, () -> ValidationUtil.validateProductId(null));
        assertThrows(InvalidDataException.class, () -> ValidationUtil.validateProductId(""));
        assertThrows(InvalidDataException.class, () -> ValidationUtil.validateProductId("12345"));
        assertThrows(InvalidDataException.class, () -> ValidationUtil.validateProductId("1234567"));
        assertThrows(InvalidDataException.class, () -> ValidationUtil.validateProductId("12345a"));
        assertThrows(InvalidDataException.class, () -> ValidationUtil.validateProductId("abcdef"));
    }

    @Test
    void validateAmount_ValidAmount() {
        assertDoesNotThrow(() -> ValidationUtil.validateAmount(BigDecimal.valueOf(0.01)));
        assertDoesNotThrow(() -> ValidationUtil.validateAmount(BigDecimal.valueOf(100)));
        assertDoesNotThrow(() -> ValidationUtil.validateAmount(BigDecimal.valueOf(1000.50)));
    }

    @Test
    void validateAmount_InvalidAmount() {
        assertThrows(InvalidDataException.class, () -> ValidationUtil.validateAmount(BigDecimal.ZERO));
        assertThrows(InvalidDataException.class, () -> ValidationUtil.validateAmount(BigDecimal.valueOf(-1)));
        assertThrows(InvalidDataException.class, () -> ValidationUtil.validateAmount(BigDecimal.valueOf(-100.50)));
    }

    @Test
    void validateCardActive_ActiveCard() {
        assertDoesNotThrow(() -> ValidationUtil.validateCardActive(activeCard));
    }

    @Test
    void validateCardActive_InactiveCard() {
        assertThrows(BusinessException.class, () -> ValidationUtil.validateCardActive(inactiveCard));
    }

    @Test
    void validateCardNotBlocked_NotBlockedCard() {
        assertDoesNotThrow(() -> ValidationUtil.validateCardNotBlocked(activeCard));
        assertDoesNotThrow(() -> ValidationUtil.validateCardNotBlocked(inactiveCard));
    }

    @Test
    void validateCardNotBlocked_BlockedCard() {
        assertThrows(BusinessException.class, () -> ValidationUtil.validateCardNotBlocked(blockedCard));
    }

    @Test
    void validateCardNotExpired_NotExpiredCard() {
        assertDoesNotThrow(() -> ValidationUtil.validateCardNotExpired(activeCard));
        assertDoesNotThrow(() -> ValidationUtil.validateCardNotExpired(inactiveCard));
    }

    @Test
    void validateCardNotExpired_ExpiredCard() {
        assertThrows(BusinessException.class, () -> ValidationUtil.validateCardNotExpired(expiredCard));
    }

    @Test
    void validateSufficientBalance_SufficientBalance() {
        assertDoesNotThrow(() -> ValidationUtil.validateSufficientBalance(activeCard, BigDecimal.valueOf(500)));
        assertDoesNotThrow(() -> ValidationUtil.validateSufficientBalance(activeCard, BigDecimal.valueOf(1000)));
    }

    @Test
    void validateSufficientBalance_InsufficientBalance() {
        assertThrows(BusinessException.class, () -> ValidationUtil.validateSufficientBalance(activeCard, BigDecimal.valueOf(1500)));
        assertThrows(BusinessException.class, () -> ValidationUtil.validateSufficientBalance(activeCard, BigDecimal.valueOf(2000)));
    }

    @Test
    void validateCardNotActive_InactiveCard() {
        assertDoesNotThrow(() -> ValidationUtil.validateCardNotActive(inactiveCard));
    }

    @Test
    void validateCardNotActive_ActiveCard() {
        assertThrows(BusinessException.class, () -> ValidationUtil.validateCardNotActive(activeCard));
    }
}