package pe.edu.poo.domain;

import java.time.LocalDateTime;

public record ExecutionHistory(
        LocalDateTime executedAt,
        String strategyId,
        int studentCount,
        int gradeCount,
        long elapsedMillis,
        String selectionReason,
        double overallAverage) { }
