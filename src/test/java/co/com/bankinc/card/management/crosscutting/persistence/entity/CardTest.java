package co.com.bankinc.card.management.crosscutting.persistence.entity;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.*;

class CardTest {

    private Card card;

    @BeforeEach
    void setUp() {
        card = Card.builder()
                .cardId("1234567890123456")
                .productId("123456")
                .holderName("Test User")
                .expirationDate(LocalDate.now().plusYears(3))
                .balance(BigDecimal.valueOf(1000))
                .active(true)
                .blocked(false)
                .build();
    }

    @Test
    void onCreate_ShouldSetTimestamps() {
        LocalDateTime beforeCreate = LocalDateTime.now().minusSeconds(1);
        
        card.onCreate();
        
        LocalDateTime afterCreate = LocalDateTime.now().plusSeconds(1);
        
        assertNotNull(card.getCreatedAt());
        assertNotNull(card.getUpdatedAt());
        assertTrue(card.getCreatedAt().isAfter(beforeCreate));
        assertTrue(card.getCreatedAt().isBefore(afterCreate));
        assertTrue(card.getUpdatedAt().isAfter(beforeCreate));
        assertTrue(card.getUpdatedAt().isBefore(afterCreate));
        assertEquals(card.getCreatedAt(), card.getUpdatedAt());
    }

    @Test
    void onUpdate_ShouldUpdateTimestamp() {
        card.onCreate();
        LocalDateTime originalCreatedAt = card.getCreatedAt();
        LocalDateTime originalUpdatedAt = card.getUpdatedAt();
        
        try {
            Thread.sleep(10); // Pequeña pausa para asegurar diferencia en timestamp
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        
        card.onUpdate();
        
        assertEquals(originalCreatedAt, card.getCreatedAt()); // createdAt no debe cambiar
        assertNotEquals(originalUpdatedAt, card.getUpdatedAt()); // updatedAt debe cambiar
        assertTrue(card.getUpdatedAt().isAfter(originalUpdatedAt));
    }

    @Test
    void builder_ShouldCreateCardWithAllFields() {
        LocalDate expirationDate = LocalDate.now().plusYears(3);
        BigDecimal balance = BigDecimal.valueOf(1500.50);
        
        Card builtCard = Card.builder()
                .cardId("9876543210987654")
                .productId("654321")
                .holderName("John Doe")
                .expirationDate(expirationDate)
                .balance(balance)
                .active(false)
                .blocked(true)
                .build();
        
        assertEquals("9876543210987654", builtCard.getCardId());
        assertEquals("654321", builtCard.getProductId());
        assertEquals("John Doe", builtCard.getHolderName());
        assertEquals(expirationDate, builtCard.getExpirationDate());
        assertEquals(balance, builtCard.getBalance());
        assertFalse(builtCard.isActive());
        assertTrue(builtCard.isBlocked());
    }

    @Test
    void noArgsConstructor_ShouldCreateEmptyCard() {
        Card emptyCard = new Card();
        
        assertNull(emptyCard.getCardId());
        assertNull(emptyCard.getProductId());
        assertNull(emptyCard.getHolderName());
        assertNull(emptyCard.getExpirationDate());
        assertNull(emptyCard.getBalance());
        assertFalse(emptyCard.isActive());
        assertFalse(emptyCard.isBlocked());
        assertNull(emptyCard.getCreatedAt());
        assertNull(emptyCard.getUpdatedAt());
    }

    @Test
    void allArgsConstructor_ShouldCreateCardWithAllParameters() {
        LocalDate expirationDate = LocalDate.now().plusYears(2);
        BigDecimal balance = BigDecimal.valueOf(2000);
        LocalDateTime now = LocalDateTime.now();
        
        Card fullCard = new Card(
                "1111222233334444",
                "111122",
                "Jane Smith",
                expirationDate,
                balance,
                true,
                false,
                now,
                now
        );
        
        assertEquals("1111222233334444", fullCard.getCardId());
        assertEquals("111122", fullCard.getProductId());
        assertEquals("Jane Smith", fullCard.getHolderName());
        assertEquals(expirationDate, fullCard.getExpirationDate());
        assertEquals(balance, fullCard.getBalance());
        assertTrue(fullCard.isActive());
        assertFalse(fullCard.isBlocked());
        assertEquals(now, fullCard.getCreatedAt());
        assertEquals(now, fullCard.getUpdatedAt());
    }
}