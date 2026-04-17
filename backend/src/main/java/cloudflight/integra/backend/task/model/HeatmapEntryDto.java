package cloudflight.integra.backend.task.model;

import java.time.LocalDate;

public record HeatmapEntryDto(LocalDate date, long count) {}
