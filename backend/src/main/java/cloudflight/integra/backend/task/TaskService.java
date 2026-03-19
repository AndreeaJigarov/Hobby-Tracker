package cloudflight.integra.backend.task;

import cloudflight.integra.backend.task.model.Task;
import cloudflight.integra.backend.task.model.TaskStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class TaskService {

    private final TaskRepository taskRepository;

    public TaskService(TaskRepository taskRepository) {
        this.taskRepository = taskRepository;
    }

    @Transactional(readOnly = true)
    public List<Task> getAll() {
        return taskRepository.findAll();
    }

    public Task create(Task task) {
        task.setId(null);
        if (task.getStatus() == null) {
            task.setStatus(TaskStatus.TODO);
        }
        return taskRepository.save(task);
    }

    @Transactional(readOnly = true)
    public Task getById(Long id) {
        return taskRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Task with id " + id + " not found."));
    }

    // update existing task
    public Task update(Long id, Task taskUpdate) {
        // get existing task by id
        Task existing = getById(id);

        // update fields if they are not null, otherwise keep existing values
        TaskStatus status = taskUpdate.getStatus() != null ? taskUpdate.getStatus() : existing.getStatus();
        existing.setStatus(status);

        return taskRepository.save(existing);
    }
}
