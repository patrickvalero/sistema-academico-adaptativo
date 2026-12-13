package pe.edu.poo.adaptive;

import pe.edu.poo.api.ExecutionContext;

/** Aplica dos reglas explícitas y un caso de adaptación para cargas grandes. */
public class AdaptiveSelector {
    public Selection select(ExecutionContext context) {
        if (context.studentCount() <= 100 && context.gradeCount() <= 500) {
            return new Selection("java-basic", "Regla 1: carga pequeña (hasta 100 estudiantes y 500 notas).");
        }
        if (context.studentCount() <= 1_000 && context.gradeCount() <= 5_000) {
            return new Selection("java-streams", "Regla 2: carga mediana (hasta 1 000 estudiantes y 5 000 notas).");
        }
        return new Selection("scala-functional", "Caso de carga grande: supera al menos uno de los límites medianos.");
    }
}
