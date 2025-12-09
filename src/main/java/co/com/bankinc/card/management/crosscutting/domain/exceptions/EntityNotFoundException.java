package co.com.bankinc.card.management.crosscutting.domain.exceptions;


public class EntityNotFoundException extends RuntimeException {

    public EntityNotFoundException(String message) {
        super(message);
    }
}
