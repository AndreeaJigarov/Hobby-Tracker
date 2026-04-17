package cloudflight.integra.backend.task;

import cloudflight.integra.backend.task.model.HeatmapEntryDto;
import cloudflight.integra.backend.task.model.TaskDto;
import cloudflight.integra.backend.task.model.TaskStatus;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

//task should produce a json value
@RestController
@RequestMapping(value = "/tasks", produces = MediaType.APPLICATION_JSON_VALUE)
public class TaskController {

    private final TaskService taskService;
    private final TaskMapper taskMapper;

    public TaskController(TaskService taskService, TaskMapper taskMapper) {
        this.taskService = taskService;
        this.taskMapper = taskMapper;
    }

    @GetMapping
    public List<TaskDto> getAllTasks() {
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

    // update task by using id
    @PutMapping("/{id}")
    public TaskDto update(@PathVariable Long id, @RequestBody TaskDto dto) {
        return taskMapper.toDto(
            taskService.update(id, taskMapper.toEntity(dto))
        );
    }

    @PatchMapping("/{id}/status")
    public TaskDto updateStatus(@PathVariable Long id, @RequestBody TaskStatus newStatus) {
        return taskMapper.toDto(
            taskService.updateStatus(id, newStatus)
        );
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        taskService.delete(id);
    }

    @GetMapping("/heatmap")
    public List<HeatmapEntryDto> getHeatmap() {
        return taskService.getHeatmapData()
            .stream()
            .map(taskMapper::toDto)
            .collect(Collectors.toList());
    }
}
