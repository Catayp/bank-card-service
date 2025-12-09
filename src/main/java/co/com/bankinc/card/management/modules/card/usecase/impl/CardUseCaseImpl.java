package co.com.bankinc.card.management.modules.card.usecase.impl;

import co.com.bankinc.card.management.crosscutting.domain.constants.CardConstants;
import co.com.bankinc.card.management.crosscutting.domain.constants.ExceptionConstants;
import co.com.bankinc.card.management.crosscutting.domain.dtos.CardDto;
import co.com.bankinc.card.management.crosscutting.domain.exceptions.EntityNotFoundException;
import co.com.bankinc.card.management.crosscutting.utils.CardNumberGenerator;
import co.com.bankinc.card.management.crosscutting.utils.ValidationUtil;
import co.com.bankinc.card.management.modules.card.dataproviders.CardDataProvider;
import co.com.bankinc.card.management.modules.card.usecase.CardUseCase;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDate;

/**
 * Implementation of CardUseCase.
 */
@Service
@RequiredArgsConstructor
@Slf4j
public class CardUseCaseImpl implements CardUseCase {

    private final CardDataProvider cardDataProvider;

    @Override
    public String generateCardNumber(String productId) {
        log.info("Generando número de tarjeta para producto ID: {}", productId);
        ValidationUtil.validateProductId(productId);
        return CardNumberGenerator.generateCardNumber(productId);
        //cardDataProvider.save(buildNewCard(cardNumber, productId));

    }

    @Override
    public CardDto enrollCard(String cardId) {
        log.info("Activando tarjeta: {}", cardId);
        return cardDataProvider.save(buildNewCard(cardId));
//        CardDto card = findCard(cardId);
//        ValidationUtil.validateCardNotActive(card);
//        ValidationUtil.validateCardNotBlocked(card);
//        card.setActive(true);
//        return cardDataProvider.save(card);
    }

    @Override
    public CardDto blockCard(String cardId) {
        log.info("Bloqueando tarjeta: {}", cardId);
        CardDto card = findCard(cardId);
        card.setBlocked(true);
        return cardDataProvider.save(card);
    }

    @Override
    public CardDto rechargeBalance(String cardId, BigDecimal balance) {
        log.info("Recargando saldo para tarjeta: {}", cardId);
        ValidationUtil.validateAmount(balance);
        CardDto card = findCard(cardId);
        ValidationUtil.validateCardActive(card);
        ValidationUtil.validateCardNotBlocked(card);
        card.setBalance(card.getBalance().add(balance));
        return cardDataProvider.save(card);
    }
    @Override
    public CardDto restBalance(String cardId, BigDecimal balance) {
        log.info("restando saldo para tarjeta: {}", cardId);
        CardDto card = findCard(cardId);
        ValidationUtil.validateCardActive(card);
        ValidationUtil.validateCardNotBlocked(card);
        card.setBalance(card.getBalance().add(balance));
        return cardDataProvider.save(card);
    }

    @Override
    public CardDto getBalance(String cardId) {
        log.info("Consultando saldo para tarjeta: {}", cardId);
        return findCard(cardId);
    }

    private CardDto findCard(String cardId) {
        return cardDataProvider.findById(cardId)
                .orElseThrow(() -> new EntityNotFoundException(String.format(ExceptionConstants.CARD_NOT_FOUND, cardId)));
    }

    private CardDto buildNewCard(String cardNumber) {
        return CardDto.builder()
                .cardId(cardNumber)
                .productId(cardNumber.substring(0, 6))
                .holderName("Card Holder")
                .expirationDate(LocalDate.now().plusYears(CardConstants.EXPIRATION_YEARS))
                .balance(BigDecimal.ZERO)
                .active(true)
                .blocked(false)
                .build();
    }
}
