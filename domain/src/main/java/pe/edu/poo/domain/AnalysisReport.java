package pe.edu.poo.domain;

public record AnalysisReport(
        int studentCount,
        int gradeCount,
        int approvedStudents,
        int failedStudents,
        double overallAverage,
        double highestGrade,
        double lowestGrade) { }
