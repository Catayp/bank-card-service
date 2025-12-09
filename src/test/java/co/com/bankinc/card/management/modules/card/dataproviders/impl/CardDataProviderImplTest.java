package co.com.bankinc.card.management.modules.card.dataproviders.impl;

import co.com.bankinc.card.management.crosscutting.domain.dtos.CardDto;
import co.com.bankinc.card.management.crosscutting.domain.translators.CardTranslator;
import co.com.bankinc.card.management.crosscutting.persistence.entity.Card;
import co.com.bankinc.card.management.crosscutting.persistence.repository.CardRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class CardDataProviderImplTest {

    @Mock
    private CardRepository cardRepository;

    @Mock
    private CardTranslator cardTranslator;

    @InjectMocks
    private CardDataProviderImpl cardDataProvider;

    private CardDto cardDto;
    private Card cardEntity;

    @BeforeEach
    void setUp() {
        cardDto = CardDto.builder()
                .cardId("1234567890123456")
                .productId("123456")
                .holderName("Test User")
                .expirationDate(LocalDate.now().plusYears(3))
                .balance(BigDecimal.valueOf(1000))
                .active(true)
                .blocked(false)
                .build();

        cardEntity = Card.builder()
                .cardId("1234567890123456")
                .productId("123456")
                .holderName("Test User")
                .expirationDate(LocalDate.now().plusYears(3))
                .balance(BigDecimal.valueOf(1000))
                .active(true)
                .blocked(false)
                .createdAt(LocalDateTime.now())
                .updatedAt(LocalDateTime.now())
                .build();
    }

    @Test
    void save_Success() {
        when(cardTranslator.toEntity(any(CardDto.class))).thenReturn(cardEntity);
        when(cardRepository.save(any(Card.class))).thenReturn(cardEntity);
        when(cardTranslator.toDto(any(Card.class))).thenReturn(cardDto);

        CardDto result = cardDataProvider.save(cardDto);

        assertNotNull(result);
        assertEquals(cardDto.getCardId(), result.getCardId());
        assertEquals(cardDto.getProductId(), result.getProductId());
        assertEquals(cardDto.getBalance(), result.getBalance());

        verify(cardTranslator).toEntity(cardDto);
        verify(cardRepository).save(cardEntity);
        verify(cardTranslator).toDto(cardEntity);
    }

    @Test
    void findById_Success() {
        when(cardRepository.findById(anyString())).thenReturn(Optional.of(cardEntity));
        when(cardTranslator.toDto(any(Card.class))).thenReturn(cardDto);

        Optional<CardDto> result = cardDataProvider.findById("1234567890123456");

        assertTrue(result.isPresent());
        assertEquals(cardDto.getCardId(), result.get().getCardId());
        assertEquals(cardDto.getProductId(), result.get().getProductId());

        verify(cardRepository).findById("1234567890123456");
        verify(cardTranslator).toDto(cardEntity);
    }

    @Test
    void findById_NotFound() {
        when(cardRepository.findById(anyString())).thenReturn(Optional.empty());

        Optional<CardDto> result = cardDataProvider.findById("1234567890123456");

        assertFalse(result.isPresent());

        verify(cardRepository).findById("1234567890123456");
        verify(cardTranslator, never()).toDto(any(Card.class));
    }

    @Test
    void save_WithNullInput() {
        when(cardTranslator.toEntity(null)).thenReturn(null);
        when(cardRepository.save(null)).thenThrow(new IllegalArgumentException("Entity cannot be null"));

        assertThrows(IllegalArgumentException.class, () -> cardDataProvider.save(null));

        verify(cardTranslator).toEntity(null);
        verify(cardRepository).save(null);
    }
}