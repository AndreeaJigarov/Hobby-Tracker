package cloudflight.integra.backend.task;

import cloudflight.integra.backend.task.model.Task;
import cloudflight.integra.backend.task.model.TaskStatus;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

// Acestea sunt importurile care lipseau și dădeau erori roșii
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class TaskServiceTest {

    @Mock
    private TaskRepository taskRepository;

    @InjectMocks
    private TaskService taskService;

    @Test
    void delete_ShouldThrowException_WhenTaskIsDone() {

        Long id = 1L;
        Task t = new Task();
        t.setId(id);
        t.setStatus(TaskStatus.DONE);

        when(taskRepository.findById(id)).thenReturn(Optional.of(t));


        assertThrows(IllegalStateException.class, () -> taskService.delete(id));
        verify(taskRepository, never()).deleteById(any());
    }

    @Test
    void update_ShouldThrowException_WhenTaskIsDone() {

        Long id = 2L;
        Task existingTask = new Task();
        existingTask.setId(id);
        existingTask.setStatus(TaskStatus.DONE);

        Task updateData = new Task();
        updateData.setTitle("Titlu Nou");

        when(taskRepository.findById(id)).thenReturn(Optional.of(existingTask));


        assertThrows(IllegalStateException.class, () -> taskService.update(id, updateData));
        verify(taskRepository, never()).save(any());
    }

    @Test
    void update_ShouldSaveTask_WhenTaskIsNotDone() {

        Long id = 3L;
        Task existingTask = new Task();
        existingTask.setId(id);
        existingTask.setStatus(TaskStatus.TODO);

        Task updateData = new Task();
        updateData.setTitle("Titlu Nou");

        when(taskRepository.findById(id)).thenReturn(Optional.of(existingTask));

        when(taskRepository.save(any(Task.class))).thenAnswer(i -> i.getArguments()[0]);


        Task result = taskService.update(id, updateData);


        assertEquals("Titlu Nou", result.getTitle());
        verify(taskRepository, times(1)).save(any(Task.class));
    }

    @Test
    void updateStatus_ShouldThrowException_WhenTaskIsDone() {

        Long taskId = 1L;
        Task existingTask = new Task();
        existingTask.setId(taskId);
        existingTask.setStatus(TaskStatus.DONE);


        when(taskRepository.findById(taskId)).thenReturn(Optional.of(existingTask));


        assertThrows(IllegalStateException.class, () -> {
            taskService.updateStatus(taskId, TaskStatus.TODO);
        });


        verify(taskRepository, never()).save(any());
    }
}
