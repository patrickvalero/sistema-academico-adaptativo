package pe.edu.poo.plugins.java;

import pe.edu.poo.api.ExecutionContext;
import pe.edu.poo.api.ProcessingException;
import pe.edu.poo.api.Result;
import pe.edu.poo.api.Strategy;
import pe.edu.poo.domain.AnalysisReport;
import pe.edu.poo.domain.Grade;
import pe.edu.poo.domain.GradeBookSnapshot;
import pe.edu.poo.domain.Student;

import java.util.List;

/** Procesador sencillo basado en ciclos tradicionales. */
public class BasicJavaStrategy implements Strategy<GradeBookSnapshot, AnalysisReport> {
    @Override public String id() { return "java-basic"; }
    @Override public boolean supports(ExecutionContext c) {
        return c.studentCount() <= 100 && c.gradeCount() <= 500;
    }
    @Override public Result<AnalysisReport> execute(GradeBookSnapshot input) throws ProcessingException {
        try {
            int gradesCount = 0, approved = 0, failed = 0;
            double sum = 0.0, highest = Double.NEGATIVE_INFINITY, lowest = Double.POSITIVE_INFINITY;
            for (Student student : input.students()) {
                List<Grade> grades = student.getGrades();
                double studentSum = 0.0;
                for (Grade grade : grades) {
                    double score = grade.score();
                    studentSum += score; sum += score; gradesCount++;
                    highest = Math.max(highest, score); lowest = Math.min(lowest, score);
                }
                if (!grades.isEmpty()) {
                    if (studentSum / grades.size() >= 11.0) approved++; else failed++;
                }
            }
            AnalysisReport report = new AnalysisReport(input.students().size(), gradesCount, approved, failed,
                    gradesCount == 0 ? 0.0 : sum / gradesCount,
                    gradesCount == 0 ? 0.0 : highest,
                    gradesCount == 0 ? 0.0 : lowest);
            return Result.success(report);
        } catch (RuntimeException ex) {
            throw new ProcessingException("No se pudo analizar las calificaciones con Java básico.", ex);
        }
    }
}
