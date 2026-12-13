package pe.edu.poo.domain;

public record Grade(String subject, double score) {
    public Grade {
        if (subject == null || subject.isBlank()) throw new IllegalArgumentException("El curso es obligatorio.");
        if (!Double.isFinite(score) || score < 0 || score > 20) throw new IllegalArgumentException("La nota debe estar entre 0 y 20.");
    }
}
