package co.com.bankinc.card.management.modules.card.usecase;

import co.com.bankinc.card.management.crosscutting.domain.dtos.CardDto;
import co.com.bankinc.card.management.crosscutting.domain.exceptions.BusinessException;
import co.com.bankinc.card.management.crosscutting.domain.exceptions.EntityNotFoundException;
import co.com.bankinc.card.management.crosscutting.domain.exceptions.InvalidDataException;
import co.com.bankinc.card.management.modules.card.dataproviders.CardDataProvider;
import co.com.bankinc.card.management.modules.card.usecase.impl.CardUseCaseImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class CardUseCaseImplTest {

    @Mock
    private CardDataProvider cardDataProvider;

    @InjectMocks
    private CardUseCaseImpl cardUseCase;

    private CardDto activeCard;
    private CardDto inactiveCard;
    private CardDto blockedCard;

    @BeforeEach
    void setUp() {
        activeCard = CardDto.builder()
                .cardId("1234567890123456")
                .productId("123456")
                .holderName("Test User")
                .expirationDate(LocalDate.now().plusYears(3))
                .balance(BigDecimal.valueOf(1000))
                .active(true)
                .blocked(false)
                .build();

        inactiveCard = CardDto.builder()
                .cardId("1234567890123456")
                .productId("123456")
                .holderName("Test User")
                .expirationDate(LocalDate.now().plusYears(3))
                .balance(BigDecimal.ZERO)
                .active(false)
                .blocked(false)
                .build();

        blockedCard = CardDto.builder()
                .cardId("1234567890123456")
                .productId("123456")
                .holderName("Test User")
                .expirationDate(LocalDate.now().plusYears(3))
                .balance(BigDecimal.valueOf(1000))
                .active(true)
                .blocked(true)
                .build();
    }

    @Test
    void generateCardNumber_Success() {
        String cardNumber = cardUseCase.generateCardNumber("123456");
        
        assertNotNull(cardNumber);
        assertEquals(16, cardNumber.length());
        assertTrue(cardNumber.startsWith("123456"));
        assertTrue(cardNumber.matches("\\d{16}"));
    }

    @Test
    void generateCardNumber_InvalidProductId_TooShort() {
        assertThrows(InvalidDataException.class, () -> cardUseCase.generateCardNumber("12345"));
    }

    @Test
    void generateCardNumber_InvalidProductId_TooLong() {
        assertThrows(InvalidDataException.class, () -> cardUseCase.generateCardNumber("1234567"));
    }

    @Test
    void generateCardNumber_InvalidProductId_NonNumeric() {
        assertThrows(InvalidDataException.class, () -> cardUseCase.generateCardNumber("12345a"));
    }

    @Test
    void generateCardNumber_InvalidProductId_Null() {
        assertThrows(InvalidDataException.class, () -> cardUseCase.generateCardNumber(null));
    }

    @Test
    void enrollCard_Success() {
        when(cardDataProvider.save(any(CardDto.class))).thenReturn(activeCard);
        
        CardDto result = cardUseCase.enrollCard("1234567890123456");
        
        assertNotNull(result);
        assertTrue(result.isActive());
        assertFalse(result.isBlocked());
        assertEquals("1234567890123456", result.getCardId());
        verify(cardDataProvider).save(any(CardDto.class));
    }

    @Test
    void rechargeBalance_Success() {
        when(cardDataProvider.findById(anyString())).thenReturn(Optional.of(activeCard));
        when(cardDataProvider.save(any(CardDto.class))).thenReturn(activeCard);
        
        CardDto result = cardUseCase.rechargeBalance("1234567890123456", BigDecimal.valueOf(500));
        
        assertNotNull(result);
        verify(cardDataProvider).findById("1234567890123456");
        verify(cardDataProvider).save(any(CardDto.class));
    }

    @Test
    void rechargeBalance_InvalidAmount_Zero() {
        assertThrows(InvalidDataException.class, () -> 
            cardUseCase.rechargeBalance("1234567890123456", BigDecimal.ZERO));
    }

    @Test
    void rechargeBalance_InvalidAmount_Negative() {
        assertThrows(InvalidDataException.class, () -> 
            cardUseCase.rechargeBalance("1234567890123456", BigDecimal.valueOf(-100)));
    }

    @Test
    void rechargeBalance_CardNotFound() {
        when(cardDataProvider.findById(anyString())).thenReturn(Optional.empty());
        
        assertThrows(EntityNotFoundException.class, () -> 
            cardUseCase.rechargeBalance("1234567890123456", BigDecimal.valueOf(500)));
    }

    @Test
    void rechargeBalance_InactiveCard() {
        when(cardDataProvider.findById(anyString())).thenReturn(Optional.of(inactiveCard));
        
        assertThrows(BusinessException.class, () -> 
            cardUseCase.rechargeBalance("1234567890123456", BigDecimal.valueOf(500)));
    }

    @Test
    void rechargeBalance_BlockedCard() {
        when(cardDataProvider.findById(anyString())).thenReturn(Optional.of(blockedCard));
        
        assertThrows(BusinessException.class, () -> 
            cardUseCase.rechargeBalance("1234567890123456", BigDecimal.valueOf(500)));
    }

    @Test
    void restBalance_Success() {
        when(cardDataProvider.findById(anyString())).thenReturn(Optional.of(activeCard));
        when(cardDataProvider.save(any(CardDto.class))).thenReturn(activeCard);
        
        CardDto result = cardUseCase.restBalance("1234567890123456", BigDecimal.valueOf(200));
        
        assertNotNull(result);
        verify(cardDataProvider).findById("1234567890123456");
        verify(cardDataProvider).save(any(CardDto.class));
    }

    @Test
    void restBalance_CardNotFound() {
        when(cardDataProvider.findById(anyString())).thenReturn(Optional.empty());
        
        assertThrows(EntityNotFoundException.class, () -> 
            cardUseCase.restBalance("1234567890123456", BigDecimal.valueOf(200)));
    }

    @Test
    void restBalance_InactiveCard() {
        when(cardDataProvider.findById(anyString())).thenReturn(Optional.of(inactiveCard));
        
        assertThrows(BusinessException.class, () -> 
            cardUseCase.restBalance("1234567890123456", BigDecimal.valueOf(200)));
    }

    @Test
    void restBalance_BlockedCard() {
        when(cardDataProvider.findById(anyString())).thenReturn(Optional.of(blockedCard));
        
        assertThrows(BusinessException.class, () -> 
            cardUseCase.restBalance("1234567890123456", BigDecimal.valueOf(200)));
    }

    @Test
    void blockCard_Success() {
        when(cardDataProvider.findById(anyString())).thenReturn(Optional.of(activeCard));
        when(cardDataProvider.save(any(CardDto.class))).thenReturn(blockedCard);
        
        CardDto result = cardUseCase.blockCard("1234567890123456");
        
        assertNotNull(result);
        verify(cardDataProvider).findById("1234567890123456");
        verify(cardDataProvider).save(any(CardDto.class));
    }

    @Test
    void blockCard_CardNotFound() {
        when(cardDataProvider.findById(anyString())).thenReturn(Optional.empty());
        
        assertThrows(EntityNotFoundException.class, () -> 
            cardUseCase.blockCard("1234567890123456"));
    }

    @Test
    void getBalance_Success() {
        when(cardDataProvider.findById(anyString())).thenReturn(Optional.of(activeCard));
        
        CardDto result = cardUseCase.getBalance("1234567890123456");
        
        assertNotNull(result);
        assertEquals(BigDecimal.valueOf(1000), result.getBalance());
        assertEquals("1234567890123456", result.getCardId());
        verify(cardDataProvider).findById("1234567890123456");
    }

    @Test
    void getBalance_CardNotFound() {
        when(cardDataProvider.findById(anyString())).thenReturn(Optional.empty());
        
        assertThrows(EntityNotFoundException.class, () -> 
            cardUseCase.getBalance("1234567890123456"));
    }
}
