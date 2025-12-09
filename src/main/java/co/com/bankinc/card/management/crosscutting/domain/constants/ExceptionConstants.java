package co.com.bankinc.card.management.crosscutting.domain.constants;


public final class ExceptionConstants {

    public static final String CARD_NOT_FOUND = "Tarjeta no encontrada con id: %s";
    public static final String CARD_ALREADY_ACTIVE = "La tarjeta ya está activa";
    public static final String CARD_NOT_ACTIVE = "La tarjeta no está activa";
    public static final String CARD_BLOCKED = "La tarjeta está bloqueada";
    public static final String CARD_EXPIRED = "La tarjeta ha expirado";
    public static final String INSUFFICIENT_BALANCE = "Saldo insuficiente";
    public static final String INVALID_PRODUCT_ID = "ID de producto inválido. Debe tener 6 dígitos";
    public static final String INVALID_CARD_NUMBER = "Número de tarjeta inválido";
    public static final String INVALID_AMOUNT = "El monto debe ser mayor a cero";
    public static final String TRANSACTION_NOT_FOUND = "Transacción no encontrada con id: %s";
    public static final String TRANSACTION_ALREADY_CANCELLED = "La transacción ya está anulada";

    private ExceptionConstants() {
    }
}
