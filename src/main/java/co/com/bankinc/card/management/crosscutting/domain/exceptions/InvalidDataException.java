package co.com.bankinc.card.management.crosscutting.domain.exceptions;


public class InvalidDataException extends RuntimeException {

    public InvalidDataException(String message) {
        super(message);
    }
}
