package pe.edu.poo.adaptive;

import org.junit.jupiter.api.Test;
import pe.edu.poo.api.ExecutionContext;
import static org.junit.jupiter.api.Assertions.assertEquals;

class AdaptiveSelectorTest {
    private final AdaptiveSelector selector = new AdaptiveSelector();
    @Test void selectsBasicForSmallWorkload() {
        assertEquals("java-basic", selector.select(new ExecutionContext(20, 80)).strategyId());
    }
    @Test void selectsStreamsForMediumWorkload() {
        assertEquals("java-streams", selector.select(new ExecutionContext(300, 1_200)).strategyId());
    }
    @Test void selectsScalaForLargeWorkload() {
        assertEquals("scala-functional", selector.select(new ExecutionContext(1_500, 6_000)).strategyId());
    }
}
