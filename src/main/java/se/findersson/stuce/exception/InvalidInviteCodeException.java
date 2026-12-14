package se.findersson.stuce.exception;

public class InvalidInviteCodeException extends RuntimeException {

    public InvalidInviteCodeException() {
        super("Rummets kod är ogiltig. Kontrollera koden och försök igen.");
    }
}