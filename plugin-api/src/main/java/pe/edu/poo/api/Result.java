package pe.edu.poo.api;

/** Resultado genérico para comunicar la ejecución de cualquier estrategia. */
public record Result<T>(boolean successful, T value, String message) {
    public static <T> Result<T> success(T value) {
        return new Result<>(true, value, "Procesamiento completado.");
    }
    public static <T> Result<T> failure(String message) {
        return new Result<>(false, null, message);
    }
}
