package pe.edu.poo.adaptive;

import pe.edu.poo.api.ExecutionContext;
import pe.edu.poo.api.ProcessingException;
import pe.edu.poo.api.Result;
import pe.edu.poo.api.Strategy;
import pe.edu.poo.domain.AnalysisReport;
import pe.edu.poo.domain.GradeBookSnapshot;

import java.util.Map;

public class AdaptiveProcessor {
    private static final Map<String, String> PLUGINS = Map.of(
            "java-basic", "pe.edu.poo.plugins.java.BasicJavaStrategy",
            "java-streams", "pe.edu.poo.plugins.java.StreamJavaStrategy",
            "scala-functional", "pe.edu.poo.plugins.scala.ScalaAnalysisStrategy");
    private final AdaptiveSelector selector = new AdaptiveSelector();
    private final ReflectionPluginLoader loader = new ReflectionPluginLoader();

    public AdaptiveExecution process(GradeBookSnapshot snapshot) throws PluginLoadException, ProcessingException {
        int students = snapshot.students().size();
        int grades = snapshot.totalGrades();
        ExecutionContext context = new ExecutionContext(students, grades);
        Selection selection = selector.select(context);
        String className = PLUGINS.get(selection.strategyId());
        if (className == null) throw new PluginLoadException("No existe un plugin registrado para " + selection.strategyId());

        Strategy<GradeBookSnapshot, AnalysisReport> strategy = loader.load(className);
        if (!strategy.supports(context)) {
            throw new PluginLoadException("El plugin seleccionado no admite las métricas del escenario.");
        }
        long start = System.nanoTime();
        Result<AnalysisReport> result = strategy.execute(snapshot);
        long elapsedMillis = (System.nanoTime() - start) / 1_000_000;
        if (!result.successful() || result.value() == null) {
            throw new ProcessingException(result.message());
        }
        return new AdaptiveExecution(strategy.id(), selection.reason(), elapsedMillis, result.value());
    }
}
