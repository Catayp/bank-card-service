package co.com.bankinc.card.management.crosscutting.domain.constants;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CardConstantsTest {

    @Test
    void constantValues_ShouldHaveCorrectValues() {
        assertEquals(16, CardConstants.CARD_NUMBER_LENGTH);
        assertEquals(6, CardConstants.PRODUCT_ID_LENGTH);
        assertEquals(10, CardConstants.RANDOM_DIGITS_LENGTH);
        assertEquals(3, CardConstants.EXPIRATION_YEARS);
        assertEquals("USD", CardConstants.CURRENCY);
    }
}