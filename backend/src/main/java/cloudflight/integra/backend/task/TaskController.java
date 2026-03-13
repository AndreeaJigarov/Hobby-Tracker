package cloudflight.integra.backend.task;

import cloudflight.integra.backend.task.model.TaskDto;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/tasks")
public class TaskController {

    private final TaskService taskService;
    private final TaskMapper taskMapper;

    public TaskController(TaskService taskService, TaskMapper taskMapper) {
        this.taskService = taskService;
        this.taskMapper = taskMapper;
    }

    @GetMapping
    public List<TaskDto> getAll() {
        return taskService.getAll()
            .stream()
            .map(taskMapper::toDto)
            .collect(Collectors.toList());
    }

    @PostMapping
    public TaskDto create(@RequestBody TaskDto dto) {
        return taskMapper.toDto(
            taskService.create(taskMapper.toEntity(dto))
        );
    }
}

