package se.findersson.stuce.dto;

import se.findersson.stuce.model.Room;

import java.time.LocalDateTime;

public record RoomResponse(
        Long id,
        String name,
        String description,
        LocalDateTime createdAt,
        LocalDateTime updatedAt
) {
    public static RoomResponse from(Room room) {
        return new RoomResponse(
                room.getId(),
                room.getName(),
                room.getDescription(),
                room.getCreatedAt(),
                room.getUpdatedAt()
        );
    }
}