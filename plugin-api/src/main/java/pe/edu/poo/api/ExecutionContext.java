package pe.edu.poo.api;

/** Dos métricas que describen la carga de trabajo que debe procesar el plugin. */
public record ExecutionContext(int studentCount, int gradeCount) {
    public ExecutionContext {
        if (studentCount < 0 || gradeCount < 0) {
            throw new IllegalArgumentException("Las métricas no pueden ser negativas.");
        }
    }
}
