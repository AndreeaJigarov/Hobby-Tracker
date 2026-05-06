package cloudflight.integra.backend.task;

import cloudflight.integra.backend.task.model.HeatmapEntry;
import cloudflight.integra.backend.task.model.HeatmapEntryDto;
import cloudflight.integra.backend.task.model.Task;
import cloudflight.integra.backend.task.model.TaskDto;
import cloudflight.integra.backend.task.model.TaskStatus;
import org.springframework.stereotype.Component;

@Component
public class TaskMapper {

    public TaskDto toDto(Task task) {
        return new TaskDto(
            task.getId(),
            task.getTitle(),
            task.getDescription(),
            task.getCategory(),
            task.getStatus(),
            task.getHubId(),
            task.getUserId()
        );
    }

    public Task toEntity(TaskDto dto) {
        Task task = new Task();
        task.setTitle(dto.title());
        task.setDescription(dto.description());
        task.setCategory(dto.category());
        task.setStatus(dto.status() != null ? dto.status() : TaskStatus.TODO);
        task.setHubId(dto.hubId());
        task.setUserId(dto.userId());
        return task;
    }

    public HeatmapEntryDto toDto(HeatmapEntry entry) {
        return new HeatmapEntryDto(entry.date(), entry.count());
    }
}

