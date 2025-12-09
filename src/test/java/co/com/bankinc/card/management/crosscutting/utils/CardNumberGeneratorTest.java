package co.com.bankinc.card.management.crosscutting.utils;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CardNumberGeneratorTest {

    @Test
    void generateCardNumber_Success() {
        String productId = "123456";
        String cardNumber = CardNumberGenerator.generateCardNumber(productId);

        assertNotNull(cardNumber);
        assertEquals(16, cardNumber.length());
        assertTrue(cardNumber.startsWith(productId));
        assertTrue(cardNumber.matches("\\d{16}"));
    }

    @Test
    void generateCardNumber_DifferentProductIds() {
        String productId1 = "123456";
        String productId2 = "654321";

        String cardNumber1 = CardNumberGenerator.generateCardNumber(productId1);
        String cardNumber2 = CardNumberGenerator.generateCardNumber(productId2);

        assertNotNull(cardNumber1);
        assertNotNull(cardNumber2);
        assertTrue(cardNumber1.startsWith(productId1));
        assertTrue(cardNumber2.startsWith(productId2));
        assertNotEquals(cardNumber1, cardNumber2);
    }

    @Test
    void generateCardNumber_MultipleCallsSameProductId() {
        String productId = "123456";
        String cardNumber1 = CardNumberGenerator.generateCardNumber(productId);
        String cardNumber2 = CardNumberGenerator.generateCardNumber(productId);

        assertNotNull(cardNumber1);
        assertNotNull(cardNumber2);
        assertTrue(cardNumber1.startsWith(productId));
        assertTrue(cardNumber2.startsWith(productId));
        // Los números deben ser diferentes debido a la generación aleatoria
        assertNotEquals(cardNumber1, cardNumber2);
    }

    @Test
    void generateCardNumber_ValidFormat() {
        String productId = "999999";
        String cardNumber = CardNumberGenerator.generateCardNumber(productId);

        assertNotNull(cardNumber);
        assertEquals(16, cardNumber.length());
        assertTrue(cardNumber.startsWith("999999"));
        
        // Verificar que los últimos 10 dígitos son números
        String randomPart = cardNumber.substring(6);
        assertEquals(10, randomPart.length());
        assertTrue(randomPart.matches("\\d{10}"));
    }
}