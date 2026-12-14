package se.findersson.stuce.dto;

import se.findersson.stuce.model.Room;

public record RoomJoinResult(
        Room room,
        Long userId
) {}