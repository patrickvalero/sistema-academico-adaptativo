package pe.edu.poo.plugins.java;

import org.junit.jupiter.api.Test;
import pe.edu.poo.domain.*;
import static org.junit.jupiter.api.Assertions.assertEquals;

class BasicJavaStrategyTest {
    @Test void calculatesAverageAndApprovalCounts() throws Exception {
        Student student = new Student("A01", "Ana Torres");
        student.addGrade(new Grade("POO", 16));
        student.addGrade(new Grade("Matemática", 14));
        var result = new BasicJavaStrategy().execute(new GradeBookSnapshot(java.util.List.of(student)));
        assertEquals(15.0, result.value().overallAverage(), 0.001);
        assertEquals(1, result.value().approvedStudents());
    }
}
