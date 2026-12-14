package se.findersson.stuce.exception;

public class UserNotFoundException extends RuntimeException {

    public UserNotFoundException(Long id) {
        super("Användaren med ID " + id + " hittades inte.");
    }
}