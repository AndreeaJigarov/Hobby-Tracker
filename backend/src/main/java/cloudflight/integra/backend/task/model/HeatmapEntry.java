package cloudflight.integra.backend.task.model;

import java.time.LocalDate;

public record HeatmapEntry(LocalDate date, long count) {}

