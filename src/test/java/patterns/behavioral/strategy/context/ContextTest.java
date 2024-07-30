package patterns.behavioral.strategy.context;

import org.junit.jupiter.api.Test;
import patterns.behavioral.strategy.impl.FirstStrategy;
import patterns.behavioral.strategy.impl.SecondStrategy;

import static org.junit.jupiter.api.Assertions.*;

class ContextTest {

    @Test
    void execute() {
        Context context = new Context();

        context.setStrategy(new FirstStrategy());
        assertEquals("First Strategy", context.execute());

        context.setStrategy(new SecondStrategy());
        assertEquals("Second Strategy", context.execute());
    }
}