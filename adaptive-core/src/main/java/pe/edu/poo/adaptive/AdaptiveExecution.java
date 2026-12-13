package pe.edu.poo.adaptive;

import pe.edu.poo.domain.AnalysisReport;

public record AdaptiveExecution(String strategyId, String reason, long elapsedMillis, AnalysisReport report) { }
