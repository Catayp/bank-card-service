package co.com.bankinc.card.management.crosscutting.domain.translators;

import co.com.bankinc.card.management.crosscutting.domain.dtos.CardDto;
import co.com.bankinc.card.management.crosscutting.persistence.entity.Card;
import org.springframework.stereotype.Component;

/**
 * Translator for Card entity and DTO.
 */
@Component
public class CardTranslator {

    public Card toEntity(CardDto dto) {
        return Card.builder()
                .cardId(dto.getCardId())
                .productId(dto.getProductId())
                .holderName(dto.getHolderName())
                .expirationDate(dto.getExpirationDate())
                .balance(dto.getBalance())
                .active(dto.isActive())
                .blocked(dto.isBlocked())
                .build();
    }

    public CardDto toDto(Card entity) {
        return CardDto.builder()
                .cardId(entity.getCardId())
                .productId(entity.getProductId())
                .holderName(entity.getHolderName())
                .expirationDate(entity.getExpirationDate())
                .balance(entity.getBalance())
                .active(entity.isActive())
                .blocked(entity.isBlocked())
                .build();
    }
}
