package co.com.bankinc.card.management.crosscutting.persistence.repository;

import co.com.bankinc.card.management.crosscutting.persistence.entity.Card;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.boot.test.autoconfigure.orm.jpa.TestEntityManager;
import org.springframework.test.context.TestPropertySource;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

@DataJpaTest
@TestPropertySource(properties = {
    "spring.jpa.hibernate.ddl-auto=create-drop",
    "spring.jpa.properties.hibernate.dialect=org.hibernate.dialect.H2Dialect"
})
class CardRepositoryTest {

    @Autowired
    private TestEntityManager entityManager;

    @Autowired
    private CardRepository cardRepository;

    private Card testCard;

    @BeforeEach
    void setUp() {
        testCard = Card.builder()
                .cardId("1234567890123456")
                .productId("123456")
                .holderName("Test User")
                .expirationDate(LocalDate.now().plusYears(3))
                .balance(BigDecimal.valueOf(1000))
                .active(true)
                .blocked(false)
                .build();
    }

    @Test
    void save_ShouldPersistCard() {
        Card savedCard = cardRepository.save(testCard);
        
        assertNotNull(savedCard);
        assertEquals(testCard.getCardId(), savedCard.getCardId());
        assertEquals(testCard.getProductId(), savedCard.getProductId());
        assertEquals(testCard.getHolderName(), savedCard.getHolderName());
        assertEquals(testCard.getBalance(), savedCard.getBalance());
        assertTrue(savedCard.isActive());
        assertFalse(savedCard.isBlocked());
        assertNotNull(savedCard.getCreatedAt());
        assertNotNull(savedCard.getUpdatedAt());
    }

    @Test
    void findById_ExistingCard_ShouldReturnCard() {
        entityManager.persistAndFlush(testCard);
        
        Optional<Card> foundCard = cardRepository.findById("1234567890123456");
        
        assertTrue(foundCard.isPresent());
        assertEquals(testCard.getCardId(), foundCard.get().getCardId());
        assertEquals(testCard.getProductId(), foundCard.get().getProductId());
        assertEquals(testCard.getHolderName(), foundCard.get().getHolderName());
    }

    @Test
    void findById_NonExistingCard_ShouldReturnEmpty() {
        Optional<Card> foundCard = cardRepository.findById("9999999999999999");
        
        assertFalse(foundCard.isPresent());
    }

    @Test
    void delete_ShouldRemoveCard() {
        Card savedCard = entityManager.persistAndFlush(testCard);
        
        cardRepository.delete(savedCard);
        entityManager.flush();
        
        Optional<Card> deletedCard = cardRepository.findById(savedCard.getCardId());
        assertFalse(deletedCard.isPresent());
    }

    @Test
    void existsById_ExistingCard_ShouldReturnTrue() {
        entityManager.persistAndFlush(testCard);
        
        boolean exists = cardRepository.existsById("1234567890123456");
        
        assertTrue(exists);
    }

    @Test
    void existsById_NonExistingCard_ShouldReturnFalse() {
        boolean exists = cardRepository.existsById("9999999999999999");
        
        assertFalse(exists);
    }

    @Test
    void count_ShouldReturnCorrectCount() {
        long initialCount = cardRepository.count();
        
        entityManager.persistAndFlush(testCard);
        
        Card anotherCard = Card.builder()
                .cardId("9876543210987654")
                .productId("987654")
                .holderName("Another User")
                .expirationDate(LocalDate.now().plusYears(2))
                .balance(BigDecimal.valueOf(500))
                .active(false)
                .blocked(true)
                .build();
        
        entityManager.persistAndFlush(anotherCard);
        
        long finalCount = cardRepository.count();
        assertEquals(initialCount + 2, finalCount);
    }

    @Test
    void update_ShouldModifyExistingCard() {
        Card savedCard = entityManager.persistAndFlush(testCard);
        
        savedCard.setBalance(BigDecimal.valueOf(2000));
        savedCard.setBlocked(true);
        
        Card updatedCard = cardRepository.save(savedCard);
        entityManager.flush();
        
        assertEquals(BigDecimal.valueOf(2000), updatedCard.getBalance());
        assertTrue(updatedCard.isBlocked());
        assertNotNull(updatedCard.getUpdatedAt());
    }
}