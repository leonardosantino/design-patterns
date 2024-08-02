package patterns.behavioral.visitor.visitor;

import patterns.behavioral.visitor.impl.ElementX;
import patterns.behavioral.visitor.impl.ElementY;

public interface Visitor {
    void visit(ElementX elementX);
    void visit(ElementY elementY);
}
