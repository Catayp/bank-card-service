package co.com.bankinc.card.management.modules.card.dataproviders;

import co.com.bankinc.card.management.crosscutting.domain.dtos.CardDto;

import java.util.Optional;

/**
 * Data provider interface for card operations.
 */
public interface CardDataProvider {

    CardDto save(CardDto cardDto);

    Optional<CardDto> findById(String cardId);
}
