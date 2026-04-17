package cloudflight.integra.backend.task;

import cloudflight.integra.backend.task.model.HeatmapEntry;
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
        Task existing = getById(id);
        ensureTaskIsNotDone(existing);

        // Verificăm fiecare câmp: dacă e null în update, păstrăm ce aveam deja (existing)
        if (taskUpdate.getTitle() != null) {
            existing.setTitle(taskUpdate.getTitle());
        }

        if (taskUpdate.getDescription() != null) {
            existing.setDescription(taskUpdate.getDescription());
        }

        if (taskUpdate.getCategory() != null) {
            existing.setCategory(taskUpdate.getCategory());
        }

        // Dacă metoda update permite și schimbarea statusului, aplicăm aceeași logică:
        if (taskUpdate.getStatus() != null) {
            existing.setStatus(taskUpdate.getStatus());
        }

        return taskRepository.save(existing);
    }

    public Task updateStatus(Long id, TaskStatus newStatus) {
        Task existing = getById(id);
        ensureTaskIsNotDone(existing);
        existing.setStatus(newStatus);
        return taskRepository.save(existing);
    }

    public void delete(Long id) {
        Task existing = getById(id);
        ensureTaskIsNotDone(existing);

        taskRepository.delete(existing);
    }

    private void ensureTaskIsNotDone(Task task) {
        if (TaskStatus.DONE.equals(task.getStatus())) {
            throw new IllegalStateException("Tasks marked as DONE cannot be modified.");
        }
    }

    @Transactional(readOnly = true)
    public List<HeatmapEntry> getHeatmapData() {
        java.time.LocalDateTime oneYearAgo = java.time.LocalDateTime.now().minusDays(365);
        return taskRepository.getCompletionStats(oneYearAgo);
    }
}
