package pe.edu.poo.launcher;

import org.junit.jupiter.api.Test;
import pe.edu.poo.adaptive.AdaptiveProcessor;
import pe.edu.poo.domain.*;
import java.util.ArrayList;
import static org.junit.jupiter.api.Assertions.assertEquals;

class AdaptiveProcessorIntegrationTest {
    private GradeBookSnapshot sample(int students, int gradesPerStudent) {
        var list = new ArrayList<Student>();
        for (int i = 1; i <= students; i++) {
            var student = new Student("T-" + i, "Estudiante " + i);
            for (int j = 1; j <= gradesPerStudent; j++) student.addGrade(new Grade("Curso " + j, 12 + (j % 8)));
            list.add(student);
        }
        return new GradeBookSnapshot(list);
    }
    @Test void reflectionLoadsTheThreeCompatiblePlugins() throws Exception {
        var processor = new AdaptiveProcessor();
        assertEquals("java-basic", processor.process(sample(100, 3)).strategyId());
        assertEquals("java-streams", processor.process(sample(1_000, 3)).strategyId());
        assertEquals("scala-functional", processor.process(sample(1_500, 4)).strategyId());
    }
}
