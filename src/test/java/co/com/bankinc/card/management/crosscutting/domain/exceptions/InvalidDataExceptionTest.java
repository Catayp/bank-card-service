package co.com.bankinc.card.management.crosscutting.domain.exceptions;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class InvalidDataExceptionTest {

    @Test
    void constructor_WithMessage_ShouldCreateException() {
        String message = "Invalid data provided";
        InvalidDataException exception = new InvalidDataException(message);
        
        assertEquals(message, exception.getMessage());
        assertNull(exception.getCause());
    }
}