package co.com.bankinc.card.management.crosscutting.domain.constants;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ExceptionConstantsTest {

    @Test
    void constantValues_ShouldHaveCorrectMessages() {
        assertEquals("Tarjeta no encontrada con id: %s", ExceptionConstants.CARD_NOT_FOUND);
        assertEquals("La tarjeta ya está activa", ExceptionConstants.CARD_ALREADY_ACTIVE);
        assertEquals("La tarjeta no está activa", ExceptionConstants.CARD_NOT_ACTIVE);
        assertEquals("La tarjeta está bloqueada", ExceptionConstants.CARD_BLOCKED);
        assertEquals("La tarjeta ha expirado", ExceptionConstants.CARD_EXPIRED);
        assertEquals("Saldo insuficiente", ExceptionConstants.INSUFFICIENT_BALANCE);
        assertEquals("ID de producto inválido. Debe tener 6 dígitos", ExceptionConstants.INVALID_PRODUCT_ID);
        assertEquals("Número de tarjeta inválido", ExceptionConstants.INVALID_CARD_NUMBER);
        assertEquals("El monto debe ser mayor a cero", ExceptionConstants.INVALID_AMOUNT);
        assertEquals("Transacción no encontrada con id: %s", ExceptionConstants.TRANSACTION_NOT_FOUND);
        assertEquals("La transacción ya está anulada", ExceptionConstants.TRANSACTION_ALREADY_CANCELLED);
    }
}