package pe.edu.poo.launcher;

import pe.edu.poo.adaptive.AdaptiveProcessor;
import pe.edu.poo.persistence.SqliteStudentRepository;
import java.nio.file.Path;

public class Main {
    public static void main(String[] args) {
        var repository = new SqliteStudentRepository(Path.of("data", "academic.db"));
        new ConsoleApplication(repository, new AdaptiveProcessor()).run();
    }
}
