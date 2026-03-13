package cloudflight.integra.backend.task;

import cloudflight.integra.backend.task.model.Task;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TaskRepository extends JpaRepository<Task, Long> {
}
