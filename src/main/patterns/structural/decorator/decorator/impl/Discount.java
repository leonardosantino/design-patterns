package patterns.structural.decorator.decorator.impl;

import patterns.structural.decorator.component.Component;
import patterns.structural.decorator.decorator.Decorator;

public class Discount extends Decorator {
    private double cupom;

    public Discount(Component component) {
        super(component);
    }

    public void setCupom(double cupom) {
        this.cupom = cupom;
    }

    @Override
    public double getPrice() {
        return component.getPrice() - cupom;
    }
}
