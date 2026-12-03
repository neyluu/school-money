package org.example.backend.chat.dto.response;

import org.example.backend.core.entity.User;

public record ChatUserResponse(
    Integer id,
    String firstName,
    String lastName,
    boolean deleted,
    boolean blocked
) {
    public static ChatUserResponse from(User user)
    {
        boolean deleted = user.isDeleted();
        return new ChatUserResponse(
            user.getId(),
            user.getFirstName(),
            user.getLastName(),
            deleted,
            !deleted && user.getIsBlocked()
        );
    }
}
