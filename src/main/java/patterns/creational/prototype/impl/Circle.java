package patterns.creational.prototype.impl;

import lombok.ToString;
import patterns.creational.prototype.proto.Shape;

@ToString
public class Circle extends Shape {
    public int radius;

    public Circle() {
    }

    public Circle(Circle source) {
        super(source);
        this.radius = source.radius;
    }

    @Override
    public Shape copy() {
        return new Circle(this);
    }
}
