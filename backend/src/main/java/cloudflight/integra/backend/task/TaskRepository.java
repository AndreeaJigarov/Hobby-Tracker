package cloudflight.integra.backend.task;

import cloudflight.integra.backend.task.model.HeatmapEntry;
import cloudflight.integra.backend.task.model.Task;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface TaskRepository extends JpaRepository<Task, Long> {
    @Query("SELECT new cloudflight.integra.backend.task.model.HeatmapEntry(" +
        "CAST(t.completedAt AS localdate), COUNT(t)) " +
        "FROM Task t " +
        "WHERE t.status = 'DONE' AND t.completedAt >= :startDate " +
        "GROUP BY CAST(t.completedAt AS localdate)")
    List<HeatmapEntry> getCompletionStats(java.time.LocalDateTime startDate);
}
