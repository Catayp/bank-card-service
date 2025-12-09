package co.com.bankinc.card.management.crosscutting.domain.translators;

import co.com.bankinc.card.management.crosscutting.domain.dtos.CardDto;
import co.com.bankinc.card.management.crosscutting.persistence.entity.Card;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.*;

class CardTranslatorTest {

    private CardTranslator cardTranslator;
    private CardDto cardDto;
    private Card cardEntity;

    @BeforeEach
    void setUp() {
        cardTranslator = new CardTranslator();
        
        cardDto = CardDto.builder()
                .cardId("1234567890123456")
                .productId("123456")
                .holderName("Test User")
                .expirationDate(LocalDate.of(2027, 12, 31))
                .balance(BigDecimal.valueOf(1000.50))
                .active(true)
                .blocked(false)
                .build();

        cardEntity = Card.builder()
                .cardId("1234567890123456")
                .productId("123456")
                .holderName("Test User")
                .expirationDate(LocalDate.of(2027, 12, 31))
                .balance(BigDecimal.valueOf(1000.50))
                .active(true)
                .blocked(false)
                .createdAt(LocalDateTime.now())
                .updatedAt(LocalDateTime.now())
                .build();
    }

    @Test
    void toEntity_ShouldConvertDtoToEntity() {
        Card result = cardTranslator.toEntity(cardDto);

        assertNotNull(result);
        assertEquals(cardDto.getCardId(), result.getCardId());
        assertEquals(cardDto.getProductId(), result.getProductId());
        assertEquals(cardDto.getHolderName(), result.getHolderName());
        assertEquals(cardDto.getExpirationDate(), result.getExpirationDate());
        assertEquals(cardDto.getBalance(), result.getBalance());
        assertEquals(cardDto.isActive(), result.isActive());
        assertEquals(cardDto.isBlocked(), result.isBlocked());
    }

    @Test
    void toDto_ShouldConvertEntityToDto() {
        CardDto result = cardTranslator.toDto(cardEntity);

        assertNotNull(result);
        assertEquals(cardEntity.getCardId(), result.getCardId());
        assertEquals(cardEntity.getProductId(), result.getProductId());
        assertEquals(cardEntity.getHolderName(), result.getHolderName());
        assertEquals(cardEntity.getExpirationDate(), result.getExpirationDate());
        assertEquals(cardEntity.getBalance(), result.getBalance());
        assertEquals(cardEntity.isActive(), result.isActive());
        assertEquals(cardEntity.isBlocked(), result.isBlocked());
    }

    @Test
    void toEntity_WithInactiveBlockedCard_ShouldConvert() {
        CardDto inactiveDto = CardDto.builder()
                .cardId("9999999999999999")
                .productId("999999")
                .holderName("Inactive User")
                .expirationDate(LocalDate.of(2025, 1, 1))
                .balance(BigDecimal.ZERO)
                .active(false)
                .blocked(true)
                .build();

        Card result = cardTranslator.toEntity(inactiveDto);

        assertNotNull(result);
        assertEquals("9999999999999999", result.getCardId());
        assertEquals("999999", result.getProductId());
        assertEquals("Inactive User", result.getHolderName());
        assertEquals(LocalDate.of(2025, 1, 1), result.getExpirationDate());
        assertEquals(BigDecimal.ZERO, result.getBalance());
        assertFalse(result.isActive());
        assertTrue(result.isBlocked());
    }

    @Test
    void toDto_WithInactiveBlockedEntity_ShouldConvert() {
        Card inactiveEntity = Card.builder()
                .cardId("9999999999999999")
                .productId("999999")
                .holderName("Inactive User")
                .expirationDate(LocalDate.of(2025, 1, 1))
                .balance(BigDecimal.ZERO)
                .active(false)
                .blocked(true)
                .build();

        CardDto result = cardTranslator.toDto(inactiveEntity);

        assertNotNull(result);
        assertEquals("9999999999999999", result.getCardId());
        assertEquals("999999", result.getProductId());
        assertEquals("Inactive User", result.getHolderName());
        assertEquals(LocalDate.of(2025, 1, 1), result.getExpirationDate());
        assertEquals(BigDecimal.ZERO, result.getBalance());
        assertFalse(result.isActive());
        assertTrue(result.isBlocked());
    }
}