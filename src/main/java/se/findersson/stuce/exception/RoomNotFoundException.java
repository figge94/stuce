package se.findersson.stuce.exception;

public class RoomNotFoundException extends RuntimeException {

    public RoomNotFoundException(Long id) {
        super("Rum med ID " + id + " hittades inte.");
    }
}