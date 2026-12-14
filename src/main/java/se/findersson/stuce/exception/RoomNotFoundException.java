package se.findersson.stuce.exception;

public class RoomNotFoundException extends RuntimeException {

    public RoomNotFoundException(Long id) {
        super("Room with ID " + id + " was not found.");
    }
}