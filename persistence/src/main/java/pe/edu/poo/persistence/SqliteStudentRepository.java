package pe.edu.poo.persistence;

import pe.edu.poo.domain.ExecutionHistory;
import pe.edu.poo.domain.Grade;
import pe.edu.poo.domain.Student;

import java.nio.file.Files;
import java.nio.file.Path;
import java.sql.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class SqliteStudentRepository implements StudentRepository {
    private final String url;

    public SqliteStudentRepository(Path databasePath) {
        try {
            Path absolute = databasePath.toAbsolutePath();
            if (absolute.getParent() != null) Files.createDirectories(absolute.getParent());
            this.url = "jdbc:sqlite:" + absolute;
            initialize();
        } catch (Exception ex) {
            throw new IllegalStateException("No se pudo inicializar la base de datos SQLite.", ex);
        }
    }

    private Connection connection() throws SQLException {
        Connection connection = DriverManager.getConnection(url);
        try (Statement statement = connection.createStatement()) { statement.execute("PRAGMA foreign_keys = ON"); }
        return connection;
    }

    private void initialize() throws SQLException {
        String students = "CREATE TABLE IF NOT EXISTS students (code TEXT PRIMARY KEY, full_name TEXT NOT NULL)";
        String grades = "CREATE TABLE IF NOT EXISTS grades (id INTEGER PRIMARY KEY AUTOINCREMENT, student_code TEXT NOT NULL, subject TEXT NOT NULL, score REAL NOT NULL CHECK(score >= 0 AND score <= 20), FOREIGN KEY(student_code) REFERENCES students(code) ON DELETE CASCADE)";
        String history = "CREATE TABLE IF NOT EXISTS processing_history (id INTEGER PRIMARY KEY AUTOINCREMENT, executed_at TEXT NOT NULL, strategy_id TEXT NOT NULL, student_count INTEGER NOT NULL, grade_count INTEGER NOT NULL, elapsed_millis INTEGER NOT NULL, selection_reason TEXT NOT NULL, overall_average REAL NOT NULL)";
        try (Connection c = connection(); Statement s = c.createStatement()) {
            s.execute(students); s.execute(grades); s.execute(history);
        }
    }

    @Override public void save(Student student) {
        String sql = "INSERT INTO students(code, full_name) VALUES(?, ?)";
        try (Connection c = connection(); PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, student.getCode()); ps.setString(2, student.getFullName()); ps.executeUpdate();
        } catch (SQLException ex) { throw new IllegalStateException("No se pudo registrar al estudiante: " + ex.getMessage(), ex); }
    }

    @Override public List<Student> findAll() {
        List<Student> students = new ArrayList<>();
        try (Connection c = connection(); PreparedStatement ps = c.prepareStatement("SELECT code, full_name FROM students ORDER BY full_name"); ResultSet rs = ps.executeQuery()) {
            while (rs.next()) students.add(loadStudent(c, rs.getString("code"), rs.getString("full_name")));
            return students;
        } catch (SQLException ex) { throw new IllegalStateException("No se pudo listar estudiantes.", ex); }
    }

    @Override public Optional<Student> findByCode(String code) {
        try (Connection c = connection(); PreparedStatement ps = c.prepareStatement("SELECT code, full_name FROM students WHERE code = ?")) {
            ps.setString(1, code);
            try (ResultSet rs = ps.executeQuery()) {
                if (!rs.next()) return Optional.empty();
                return Optional.of(loadStudent(c, rs.getString("code"), rs.getString("full_name")));
            }
        } catch (SQLException ex) { throw new IllegalStateException("No se pudo consultar al estudiante.", ex); }
    }

    private Student loadStudent(Connection c, String code, String name) throws SQLException {
        Student student = new Student(code, name);
        try (PreparedStatement ps = c.prepareStatement("SELECT subject, score FROM grades WHERE student_code = ? ORDER BY id")) {
            ps.setString(1, code);
            try (ResultSet rs = ps.executeQuery()) { while (rs.next()) student.addGrade(new Grade(rs.getString("subject"), rs.getDouble("score"))); }
        }
        return student;
    }

    @Override public void updateName(String code, String newName) {
        try (Connection c = connection(); PreparedStatement ps = c.prepareStatement("UPDATE students SET full_name = ? WHERE code = ?")) {
            ps.setString(1, newName); ps.setString(2, code);
            if (ps.executeUpdate() == 0) throw new IllegalArgumentException("No existe un estudiante con ese código.");
        } catch (SQLException ex) { throw new IllegalStateException("No se pudo actualizar al estudiante.", ex); }
    }

    @Override public void deleteByCode(String code) {
        try (Connection c = connection(); PreparedStatement ps = c.prepareStatement("DELETE FROM students WHERE code = ?")) {
            ps.setString(1, code);
            if (ps.executeUpdate() == 0) throw new IllegalArgumentException("No existe un estudiante con ese código.");
        } catch (SQLException ex) { throw new IllegalStateException("No se pudo eliminar al estudiante.", ex); }
    }

    @Override public void addGrade(String studentCode, Grade grade) {
        try (Connection c = connection(); PreparedStatement ps = c.prepareStatement("INSERT INTO grades(student_code, subject, score) VALUES(?, ?, ?)")) {
            ps.setString(1, studentCode); ps.setString(2, grade.subject()); ps.setDouble(3, grade.score()); ps.executeUpdate();
        } catch (SQLException ex) { throw new IllegalStateException("No se pudo registrar la nota. Verifica que el estudiante exista.", ex); }
    }

    @Override public void saveHistory(ExecutionHistory h) {
        String sql = "INSERT INTO processing_history(executed_at, strategy_id, student_count, grade_count, elapsed_millis, selection_reason, overall_average) VALUES(?, ?, ?, ?, ?, ?, ?)";
        try (Connection c = connection(); PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, h.executedAt().toString()); ps.setString(2, h.strategyId()); ps.setInt(3, h.studentCount());
            ps.setInt(4, h.gradeCount()); ps.setLong(5, h.elapsedMillis()); ps.setString(6, h.selectionReason());
            ps.setDouble(7, h.overallAverage()); ps.executeUpdate();
        } catch (SQLException ex) { throw new IllegalStateException("No se pudo guardar el historial.", ex); }
    }

    @Override public List<ExecutionHistory> findHistory() {
        List<ExecutionHistory> history = new ArrayList<>();
        String sql = "SELECT executed_at, strategy_id, student_count, grade_count, elapsed_millis, selection_reason, overall_average FROM processing_history ORDER BY id DESC LIMIT 20";
        try (Connection c = connection(); PreparedStatement ps = c.prepareStatement(sql); ResultSet rs = ps.executeQuery()) {
            while (rs.next()) history.add(new ExecutionHistory(LocalDateTime.parse(rs.getString("executed_at")), rs.getString("strategy_id"), rs.getInt("student_count"), rs.getInt("grade_count"), rs.getLong("elapsed_millis"), rs.getString("selection_reason"), rs.getDouble("overall_average")));
            return history;
        } catch (SQLException ex) { throw new IllegalStateException("No se pudo consultar el historial.", ex); }
    }
}
