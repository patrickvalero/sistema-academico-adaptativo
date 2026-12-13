package pe.edu.poo.launcher;

import pe.edu.poo.adaptive.AdaptiveExecution;
import pe.edu.poo.adaptive.AdaptiveProcessor;
import pe.edu.poo.api.ProcessingException;
import pe.edu.poo.adaptive.PluginLoadException;
import pe.edu.poo.domain.*;
import pe.edu.poo.persistence.StudentRepository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Scanner;

public class ConsoleApplication {
    private final StudentRepository repository;
    private final AdaptiveProcessor processor;
    private final Scanner scanner = new Scanner(System.in);

    public ConsoleApplication(StudentRepository repository, AdaptiveProcessor processor) {
        this.repository = repository; this.processor = processor;
    }

    public void run() {
        System.out.println("\n===============================================");
        System.out.println("       SISTEMA DE ANALISIS DE CALIFICACIONES");
        System.out.println("          MOTOR AUTOADAPTATIVO JAVA-SCALA");
        System.out.println("===============================================");
        boolean running = true;
        while (running) {
            showMenu();
            int option = readInt("Seleccione una opción: ");
            try {
                switch (option) {
                    case 1 -> registerStudent();
                    case 2 -> listStudents();
                    case 3 -> updateStudent();
                    case 4 -> deleteStudent();
                    case 5 -> registerGrade();
                    case 6 -> consultAverages();
                    case 7 -> executeAdaptiveEngine();
                    case 8 -> showHistory();
                    case 9 -> demonstrateScenarios();
                    case 10 -> { running = false; System.out.println("Gracias por utilizar el sistema."); }
                    default -> System.out.println("Opción no válida. Intente nuevamente.");
                }
            } catch (RuntimeException | PluginLoadException | ProcessingException ex) {
                System.out.println("No se pudo completar la operación: " + ex.getMessage());
            }
            if (running) pause();
        }
    }

    private void showMenu() {
        System.out.println("\n--------------- MENU PRINCIPAL ---------------");
        System.out.println("1. Registrar estudiante");
        System.out.println("2. Listar estudiantes");
        System.out.println("3. Actualizar estudiante");
        System.out.println("4. Eliminar estudiante");
        System.out.println("5. Registrar calificación");
        System.out.println("6. Consultar promedios");
        System.out.println("7. Ejecutar motor autoadaptativo");
        System.out.println("8. Consultar historial de procesamiento");
        System.out.println("9. Demostrar los tres escenarios adaptativos");
        System.out.println("10. Salir");
        System.out.println("-----------------------------------------------");
    }

    private void registerStudent() {
        String code = readText("Código del estudiante: ");
        String name = readText("Apellidos y nombres: ");
        repository.save(new Student(code, name));
        System.out.println("Estudiante registrado correctamente.");
    }

    private void listStudents() {
        List<Student> students = repository.findAll();
        if (students.isEmpty()) { System.out.println("Todavía no hay estudiantes registrados."); return; }
        System.out.println("\nCODIGO | ESTUDIANTE | NOTAS | PROMEDIO | ESTADO");
        for (Student s : students) {
            String status = s.getGrades().isEmpty() ? "Sin notas" : s.isApproved() ? "Aprobado" : "Desaprobado";
            System.out.printf("%s | %s | %d | %.2f | %s%n", s.getCode(), s.getFullName(), s.getGrades().size(), s.average(), status);
        }
    }

    private void updateStudent() {
        String code = readText("Código del estudiante: ");
        String name = readText("Nuevo nombre completo: ");
        repository.updateName(code, name);
        System.out.println("Datos actualizados correctamente.");
    }

    private void deleteStudent() {
        String code = readText("Código del estudiante que desea eliminar: ");
        String confirmation = readText("¿Confirmar eliminación? (S/N): ");
        if (confirmation.equalsIgnoreCase("S")) { repository.deleteByCode(code); System.out.println("Estudiante eliminado."); }
        else System.out.println("Operación cancelada.");
    }

    private void registerGrade() {
        String code = readText("Código del estudiante: ");
        String subject = readText("Nombre del curso: ");
        double score = readDouble("Calificación (0 a 20): ");
        repository.addGrade(code, new Grade(subject, score));
        System.out.println("Calificación registrada correctamente.");
    }

    private void consultAverages() {
        List<Student> students = repository.findAll();
        if (students.isEmpty()) { System.out.println("No hay estudiantes para consultar."); return; }
        for (Student s : students) {
            System.out.printf("%-12s %-28s Promedio: %5.2f  Estado: %s%n", s.getCode(), s.getFullName(), s.average(),
                    s.getGrades().isEmpty() ? "Sin notas" : s.isApproved() ? "Aprobado" : "Desaprobado");
        }
    }

    private void executeAdaptiveEngine() throws PluginLoadException, ProcessingException {
        List<Student> students = repository.findAll();
        if (students.isEmpty()) { System.out.println("Registre estudiantes antes de ejecutar el motor."); return; }
        AdaptiveExecution execution = processor.process(new GradeBookSnapshot(students));
        AnalysisReport r = execution.report();
        System.out.println("\n========== RESULTADO DEL MOTOR ADAPTATIVO ==========");
        System.out.println("Componente seleccionado : " + execution.strategyId());
        System.out.println("Motivo                  : " + execution.reason());
        System.out.println("Tiempo de ejecución     : " + execution.elapsedMillis() + " ms");
        System.out.println("Estudiantes procesados  : " + r.studentCount());
        System.out.println("Calificaciones          : " + r.gradeCount());
        System.out.println("Aprobados                : " + r.approvedStudents());
        System.out.println("Desaprobados             : " + r.failedStudents());
        System.out.printf("Promedio general         : %.2f%n", r.overallAverage());
        System.out.printf("Nota más alta            : %.2f%n", r.highestGrade());
        System.out.printf("Nota más baja            : %.2f%n", r.lowestGrade());
        repository.saveHistory(new ExecutionHistory(LocalDateTime.now(), execution.strategyId(), r.studentCount(), r.gradeCount(), execution.elapsedMillis(), execution.reason(), r.overallAverage()));
    }


    private void demonstrateScenarios() throws PluginLoadException, ProcessingException {
        System.out.println("\nDEMOSTRACIÓN CONTROLADA DE LOS TRES ESCENARIOS");
        runDemoScenario("Pequeño", 100, 3);
        runDemoScenario("Mediano", 1_000, 3);
        runDemoScenario("Grande", 1_500, 4);
        System.out.println("\nLa demostración utiliza datos sintéticos en memoria; no modifica el padrón de estudiantes.");
    }

    private void runDemoScenario(String label, int studentCount, int gradesPerStudent)
            throws PluginLoadException, ProcessingException {
        List<Student> demoStudents = new java.util.ArrayList<>();
        for (int i = 1; i <= studentCount; i++) {
            Student student = new Student("DEMO-" + label.toUpperCase() + "-" + i, "Estudiante de prueba " + i);
            for (int j = 1; j <= gradesPerStudent; j++) {
                double score = 10.0 + ((i + j) % 11);
                student.addGrade(new Grade("Curso " + j, score));
            }
            demoStudents.add(student);
        }
        AdaptiveExecution execution = processor.process(new GradeBookSnapshot(demoStudents));
        AnalysisReport report = execution.report();
        System.out.printf("%s: %d estudiantes, %d notas -> %s | %d ms | promedio %.2f%n",
                label, report.studentCount(), report.gradeCount(), execution.strategyId(),
                execution.elapsedMillis(), report.overallAverage());
        repository.saveHistory(new ExecutionHistory(LocalDateTime.now(), execution.strategyId(),
                report.studentCount(), report.gradeCount(), execution.elapsedMillis(),
                "Demostración sintética - " + label + ". " + execution.reason(), report.overallAverage()));
    }

    private void showHistory() {
        List<ExecutionHistory> history = repository.findHistory();
        if (history.isEmpty()) { System.out.println("Todavía no existe historial de procesamiento."); return; }
        for (ExecutionHistory h : history) {
            System.out.printf("%s | %s | estudiantes: %d | notas: %d | tiempo: %d ms | promedio: %.2f%n",
                    h.executedAt(), h.strategyId(), h.studentCount(), h.gradeCount(), h.elapsedMillis(), h.overallAverage());
        }
    }

    private String readText(String prompt) { System.out.print(prompt); return scanner.nextLine().trim(); }
    private int readInt(String prompt) {
        while (true) { try { return Integer.parseInt(readText(prompt)); }
            catch (NumberFormatException ex) { System.out.println("Ingrese un número entero válido."); } }
    }
    private double readDouble(String prompt) {
        while (true) { try { return Double.parseDouble(readText(prompt).replace(',', '.')); }
            catch (NumberFormatException ex) { System.out.println("Ingrese una calificación numérica válida."); } }
    }
    private void pause() { System.out.print("\nPresione ENTER para continuar..."); scanner.nextLine(); }
}
