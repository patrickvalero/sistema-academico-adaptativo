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

/** Procesador que utiliza colecciones, expresiones lambda y Stream API. */
public class StreamJavaStrategy implements Strategy<GradeBookSnapshot, AnalysisReport> {
    @Override public String id() { return "java-streams"; }
    @Override public boolean supports(ExecutionContext c) {
        return !(c.studentCount() <= 100 && c.gradeCount() <= 500)
                && c.studentCount() <= 1_000 && c.gradeCount() <= 5_000;
    }
    @Override public Result<AnalysisReport> execute(GradeBookSnapshot input) throws ProcessingException {
        try {
            List<Grade> grades = input.students().stream()
                    .flatMap(student -> student.getGrades().stream()).toList();
            long approved = input.students().stream().filter(s -> !s.getGrades().isEmpty() && s.average() >= 11.0).count();
            long failed = input.students().stream().filter(s -> !s.getGrades().isEmpty() && s.average() < 11.0).count();
            double average = grades.stream().mapToDouble(Grade::score).average().orElse(0.0);
            double highest = grades.stream().mapToDouble(Grade::score).max().orElse(0.0);
            double lowest = grades.stream().mapToDouble(Grade::score).min().orElse(0.0);
            return Result.success(new AnalysisReport(input.students().size(), grades.size(), (int) approved,
                    (int) failed, average, highest, lowest));
        } catch (RuntimeException ex) {
            throw new ProcessingException("No se pudo analizar las calificaciones con Java Streams.", ex);
        }
    }
}
