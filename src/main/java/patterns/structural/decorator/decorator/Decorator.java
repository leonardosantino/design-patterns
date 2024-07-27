package patterns.structural.decorator.decorator;

import patterns.structural.decorator.component.Component;

public abstract class Decorator implements Component {
    protected final Component component;

    protected Decorator(Component component) {
        this.component = component;
    }

    @Override
    public double getPrice() {
        return component.getPrice();
    }
}
