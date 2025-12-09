package co.com.bankinc.card.management.crosscutting.domain.translators;

import co.com.bankinc.card.management.crosscutting.domain.dtos.TransactionDto;
import co.com.bankinc.card.management.crosscutting.persistence.entity.Transaction;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.*;

class TransactionTranslatorTest {

    private TransactionTranslator transactionTranslator;
    private TransactionDto transactionDto;
    private Transaction transactionEntity;

    @BeforeEach
    void setUp() {
        transactionTranslator = new TransactionTranslator();
        
        LocalDateTime transactionDate = LocalDateTime.of(2024, 12, 8, 15, 30, 0);
        
        transactionDto = TransactionDto.builder()
                .transactionId(1L)
                .cardId("1234567890123456")
                .amount(BigDecimal.valueOf(250.75))
                .transactionDate(transactionDate)
                .cancelled(false)
                .build();

        transactionEntity = Transaction.builder()
                .transactionId(1L)
                .cardId("1234567890123456")
                .amount(BigDecimal.valueOf(250.75))
                .transactionDate(transactionDate)
                .cancelled(false)
                .build();
    }

    @Test
    void toEntity_ShouldConvertDtoToEntity() {
        Transaction result = transactionTranslator.toEntity(transactionDto);

        assertNotNull(result);
        assertEquals(transactionDto.getTransactionId(), result.getTransactionId());
        assertEquals(transactionDto.getCardId(), result.getCardId());
        assertEquals(transactionDto.getAmount(), result.getAmount());
        assertEquals(transactionDto.getTransactionDate(), result.getTransactionDate());
        assertEquals(transactionDto.isCancelled(), result.isCancelled());
    }

    @Test
    void toDto_ShouldConvertEntityToDto() {
        TransactionDto result = transactionTranslator.toDto(transactionEntity);

        assertNotNull(result);
        assertEquals(transactionEntity.getTransactionId(), result.getTransactionId());
        assertEquals(transactionEntity.getCardId(), result.getCardId());
        assertEquals(transactionEntity.getAmount(), result.getAmount());
        assertEquals(transactionEntity.getTransactionDate(), result.getTransactionDate());
        assertEquals(transactionEntity.isCancelled(), result.isCancelled());
    }

    @Test
    void toEntity_WithCancelledTransaction_ShouldConvert() {
        TransactionDto cancelledDto = TransactionDto.builder()
                .transactionId(2L)
                .cardId("9876543210987654")
                .amount(BigDecimal.valueOf(100.00))
                .transactionDate(LocalDateTime.of(2024, 12, 7, 10, 0, 0))
                .cancelled(true)
                .build();

        Transaction result = transactionTranslator.toEntity(cancelledDto);

        assertNotNull(result);
        assertEquals(2L, result.getTransactionId());
        assertEquals("9876543210987654", result.getCardId());
        assertEquals(BigDecimal.valueOf(100.00), result.getAmount());
        assertEquals(LocalDateTime.of(2024, 12, 7, 10, 0, 0), result.getTransactionDate());
        assertTrue(result.isCancelled());
    }

    @Test
    void toDto_WithCancelledEntity_ShouldConvert() {
        Transaction cancelledEntity = Transaction.builder()
                .transactionId(2L)
                .cardId("9876543210987654")
                .amount(BigDecimal.valueOf(100.00))
                .transactionDate(LocalDateTime.of(2024, 12, 7, 10, 0, 0))
                .cancelled(true)
                .build();

        TransactionDto result = transactionTranslator.toDto(cancelledEntity);

        assertNotNull(result);
        assertEquals(2L, result.getTransactionId());
        assertEquals("9876543210987654", result.getCardId());
        assertEquals(BigDecimal.valueOf(100.00), result.getAmount());
        assertEquals(LocalDateTime.of(2024, 12, 7, 10, 0, 0), result.getTransactionDate());
        assertTrue(result.isCancelled());
    }

    @Test
    void toEntity_WithNullTransactionId_ShouldConvert() {
        TransactionDto dtoWithoutId = TransactionDto.builder()
                .transactionId(null)
                .cardId("1111222233334444")
                .amount(BigDecimal.valueOf(50.25))
                .transactionDate(LocalDateTime.now())
                .cancelled(false)
                .build();

        Transaction result = transactionTranslator.toEntity(dtoWithoutId);

        assertNotNull(result);
        assertNull(result.getTransactionId());
        assertEquals("1111222233334444", result.getCardId());
        assertEquals(BigDecimal.valueOf(50.25), result.getAmount());
        assertFalse(result.isCancelled());
    }
}