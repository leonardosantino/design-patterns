package patterns.behavioral.visitor.impl;

import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import static org.mockito.Mockito.verify;

class VisitorImpTest {

    @Test
    void visit() {
        var visitor = Mockito.mock(VisitorImp.class);

        var elementX = new ElementX();
        var elementY = new ElementY();

        elementX.accept(visitor);
        verify(visitor).visit(elementX);

        elementY.accept(visitor);
        verify(visitor).visit(elementY);
    }
}