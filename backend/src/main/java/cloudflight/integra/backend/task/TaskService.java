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
        if (taskUpdate.getTitle() != null) {
            existing.setTitle(taskUpdate.getTitle());
        }
        if (taskUpdate.getDescription() != null) {
            existing.setDescription(taskUpdate.getDescription());
        }
        if (taskUpdate.getCategory() != null) {
            existing.setCategory(taskUpdate.getCategory());
        }
        if (taskUpdate.getStatus() != null) {
            existing.setStatus(taskUpdate.getStatus());
        }

        return taskRepository.save(existing);
    }

    //  delete function
    public void delete(Long id) {
        if (!taskRepository.existsById(id)) {
            throw new RuntimeException("Task with id " + id + " not found.");
        }
        taskRepository.deleteById(id);
    }
}
