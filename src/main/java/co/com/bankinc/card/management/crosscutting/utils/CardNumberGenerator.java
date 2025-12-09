package co.com.bankinc.card.management.crosscutting.utils;

import co.com.bankinc.card.management.crosscutting.domain.constants.CardConstants;

import java.security.SecureRandom;


public final class CardNumberGenerator {

    private static final SecureRandom RANDOM = new SecureRandom();

    private CardNumberGenerator() {
    }

    public static String generateCardNumber(String productId) {
        StringBuilder cardNumber = new StringBuilder(productId);
        
        for (int i = 0; i < CardConstants.RANDOM_DIGITS_LENGTH; i++) {
            cardNumber.append(RANDOM.nextInt(10));
        }
        
        return cardNumber.toString();
    }
}
