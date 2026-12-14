package se.findersson.stuce.dto;

import se.findersson.stuce.model.User;

public record UserResponse(
        Long id,
        String displayName
) {
    public static UserResponse from(User user) {
        return new UserResponse(
                user.getId(),
                user.getDisplayName()
        );
    }
}