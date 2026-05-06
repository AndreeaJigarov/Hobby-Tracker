package cloudflight.integra.backend.task.model;

public record TaskDto(
    Long id,
    String title,
    String description,
    String category,
    TaskStatus status,
    Long hubId,
    Long userId
) {}
