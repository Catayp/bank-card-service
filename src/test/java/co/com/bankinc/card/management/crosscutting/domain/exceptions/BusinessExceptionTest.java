package co.com.bankinc.card.management.crosscutting.domain.exceptions;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class BusinessExceptionTest {

    @Test
    void constructor_WithMessage_ShouldCreateException() {
        String message = "Business error occurred";
        BusinessException exception = new BusinessException(message);
        
        assertEquals(message, exception.getMessage());
        assertNull(exception.getCause());
    }

    @Test
    void constructor_WithMessageAndCause_ShouldCreateException() {
        String message = "Business error occurred";
        Throwable cause = new RuntimeException("Root cause");
        BusinessException exception = new BusinessException(message, cause);
        
        assertEquals(message, exception.getMessage());
        assertEquals(cause, exception.getCause());
    }
}