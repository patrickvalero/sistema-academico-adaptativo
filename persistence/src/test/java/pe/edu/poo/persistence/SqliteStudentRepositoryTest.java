package pe.edu.poo.persistence;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import pe.edu.poo.domain.Grade;
import pe.edu.poo.domain.Student;
import java.nio.file.Path;
import static org.junit.jupiter.api.Assertions.*;

class SqliteStudentRepositoryTest {
    @TempDir Path tempDir;
    @Test void savesAndRetrievesStudentAndGrade() {
        var repository = new SqliteStudentRepository(tempDir.resolve("test.db"));
        repository.save(new Student("B01", "Bryan Valero"));
        repository.addGrade("B01", new Grade("POO", 18));
        var loaded = repository.findByCode("B01").orElseThrow();
        assertEquals("Bryan Valero", loaded.getFullName());
        assertEquals(18.0, loaded.average(), 0.001);
    }
}
