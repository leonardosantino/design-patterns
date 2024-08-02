package patterns.behavioral.visitor.impl;

import patterns.behavioral.visitor.element.Element;
import patterns.behavioral.visitor.visitor.Visitor;

public class ElementX implements Element {
    @Override
    public void accept(Visitor visitor) {
        visitor.visit(this);
    }
}
