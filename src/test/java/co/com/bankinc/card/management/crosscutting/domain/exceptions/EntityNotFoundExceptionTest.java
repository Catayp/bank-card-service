package co.com.bankinc.card.management.crosscutting.domain.exceptions;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class EntityNotFoundExceptionTest {

    @Test
    void constructor_WithMessage_ShouldCreateException() {
        String message = "Entity not found";
        EntityNotFoundException exception = new EntityNotFoundException(message);
        
        assertEquals(message, exception.getMessage());
        assertNull(exception.getCause());
    }
}