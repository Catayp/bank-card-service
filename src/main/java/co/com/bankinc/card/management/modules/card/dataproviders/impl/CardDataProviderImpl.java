package co.com.bankinc.card.management.modules.card.dataproviders.impl;

import co.com.bankinc.card.management.crosscutting.domain.dtos.CardDto;
import co.com.bankinc.card.management.crosscutting.domain.translators.CardTranslator;
import co.com.bankinc.card.management.crosscutting.persistence.repository.CardRepository;
import co.com.bankinc.card.management.modules.card.dataproviders.CardDataProvider;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

/**
 * Implementation of CardDataProvider.
 */
@Component
@RequiredArgsConstructor
public class CardDataProviderImpl implements CardDataProvider {

    private final CardRepository cardRepository;
    private final CardTranslator cardTranslator;

    @Override
    @Transactional
    public CardDto save(CardDto cardDto) {
        return cardTranslator.toDto(cardRepository.save(cardTranslator.toEntity(cardDto)));
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<CardDto> findById(String cardId) {
        return cardRepository.findById(cardId).map(cardTranslator::toDto);
    }
}
