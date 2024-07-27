package patterns.structural.decorator.component.impl;

import patterns.structural.decorator.component.Component;

public class Order implements Component {
    private final double price;

    public Order(double price) {
        this.price = price;
    }

    @Override
    public double getPrice() {
        return this.price;
    }
}
