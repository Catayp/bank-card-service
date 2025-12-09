package co.com.bankinc.card.management.crosscutting.domain.translators;

import co.com.bankinc.card.management.crosscutting.domain.dtos.TransactionDto;
import co.com.bankinc.card.management.crosscutting.persistence.entity.Transaction;
import org.springframework.stereotype.Component;

/**
 * Translator for Transaction entity and DTO.
 */
@Component
public class TransactionTranslator {

    public Transaction toEntity(TransactionDto dto) {
        return Transaction.builder()
                .transactionId(dto.getTransactionId())
                .cardId(dto.getCardId())
                .amount(dto.getAmount())
                .transactionDate(dto.getTransactionDate())
                .cancelled(dto.isCancelled())
                .build();
    }

    public TransactionDto toDto(Transaction entity) {
        return TransactionDto.builder()
                .transactionId(entity.getTransactionId())
                .cardId(entity.getCardId())
                .amount(entity.getAmount())
                .transactionDate(entity.getTransactionDate())
                .cancelled(entity.isCancelled())
                .build();
    }
}
