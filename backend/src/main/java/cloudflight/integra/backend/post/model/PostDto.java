package cloudflight.integra.backend.post.model;

import java.time.LocalDateTime;

public record PostDto(
    Long id,
    String content,
    LocalDateTime createdAt,
    Long userId,
    String username
) {}
