package pe.edu.poo.domain;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Student {
    private final String code;
    private String fullName;
    private final List<Grade> grades;

    public Student(String code, String fullName) {
        if (code == null || code.isBlank()) throw new IllegalArgumentException("El código es obligatorio.");
        if (fullName == null || fullName.isBlank()) throw new IllegalArgumentException("El nombre es obligatorio.");
        this.code = code.trim();
        this.fullName = fullName.trim();
        this.grades = new ArrayList<>();
    }

    public String getCode() { return code; }
    public String getFullName() { return fullName; }
    public void setFullName(String fullName) {
        if (fullName == null || fullName.isBlank()) throw new IllegalArgumentException("El nombre es obligatorio.");
        this.fullName = fullName.trim();
    }
    public List<Grade> getGrades() { return Collections.unmodifiableList(grades); }
    public void addGrade(Grade grade) { grades.add(java.util.Objects.requireNonNull(grade)); }
    public double average() {
        return grades.stream().mapToDouble(Grade::score).average().orElse(0.0);
    }
    public boolean isApproved() { return !grades.isEmpty() && average() >= 11.0; }
}
