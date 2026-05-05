package cloudflight.integra.backend.user_connection.model;

import cloudflight.integra.backend.user.model.UserDto;

import java.time.LocalDateTime;

public record UserConnectionDto(Long id, UserDto requester, UserDto target, LocalDateTime createdAt) {
}

