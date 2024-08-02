package patterns.behavioral.visitor.element;

import patterns.behavioral.visitor.visitor.Visitor;

public interface Element {
    void accept(Visitor visitor);
}
