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

    public Task update(Long id, Task taskUpdate) {
        Task existing = getById(id);

        // nu permitem editarea daca e DONE
        if (TaskStatus.DONE.equals(existing.getStatus())) {
            throw new IllegalStateException("Tasks marked as DONE cannot be edited.");
        }

        existing.setTitle(taskUpdate.getTitle());
        existing.setDescription(taskUpdate.getDescription());
        existing.setCategory(taskUpdate.getCategory());

        return taskRepository.save(existing);
    }

    public Task updateStatus(Long id, TaskStatus newStatus) {
        Task existing = getById(id);
        existing.setStatus(newStatus);
        return taskRepository.save(existing);
    }

    public void delete(Long id) {
        Task existing = getById(id);

        // nu permitem stergerea daca e DONE
        if (TaskStatus.DONE.equals(existing.getStatus())) {
            throw new IllegalStateException("Tasks marked as DONE cannot be deleted.");
        }

        taskRepository.delete(existing);
    }
}
