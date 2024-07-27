package patterns.creational.prototype.impl;

import lombok.ToString;
import patterns.creational.prototype.proto.Shape;

@ToString
public class Rectangle extends Shape {
    public int width;
    public int height;

    public Rectangle() {
    }

    public Rectangle(Rectangle source) {
        super(source);
        this.width = source.width;
        this.height = source.height;
    }

    @Override
    public Shape copy() {
        return new Rectangle(this);
    }
}
