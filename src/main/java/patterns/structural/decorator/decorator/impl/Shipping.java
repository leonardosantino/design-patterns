package patterns.structural.decorator.decorator.impl;

import patterns.structural.decorator.component.Component;
import patterns.structural.decorator.decorator.Decorator;

public class Shipping extends Decorator {
    private double tax;

    public Shipping(Component component) {
        super(component);
    }

    public void setTax(double tax) {
        this.tax = tax;
    }

    @Override
    public double getPrice() {
        return component.getPrice() + tax;
    }
}
