package pe.edu.poo.persistence;

import pe.edu.poo.domain.ExecutionHistory;
import pe.edu.poo.domain.Grade;
import pe.edu.poo.domain.Student;
import java.util.List;
import java.util.Optional;

public interface StudentRepository {
    void save(Student student);
    List<Student> findAll();
    Optional<Student> findByCode(String code);
    void updateName(String code, String newName);
    void deleteByCode(String code);
    void addGrade(String studentCode, Grade grade);
    void saveHistory(ExecutionHistory history);
    List<ExecutionHistory> findHistory();
}
