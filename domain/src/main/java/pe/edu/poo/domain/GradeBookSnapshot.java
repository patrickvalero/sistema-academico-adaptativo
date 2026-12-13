package pe.edu.poo.domain;

import java.util.List;

public record GradeBookSnapshot(List<Student> students) {
    public GradeBookSnapshot {
        students = List.copyOf(students);
    }
    public int totalGrades() {
        return students.stream().mapToInt(student -> student.getGrades().size()).sum();
    }
}
