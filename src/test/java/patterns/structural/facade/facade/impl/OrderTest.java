package patterns.structural.facade.facade.impl;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class OrderTest {

    @Test
    void process() {
        var order = new Order();

        var expectTrue = order.process("1x Tv Samsung");
        assertTrue(expectTrue);

        var expectFalse = order.process("");
        assertFalse(expectFalse);
    }
}