package patterns.creational.prototype.impl;

import org.junit.jupiter.api.Test;
import patterns.creational.prototype.proto.Shape;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class CircleTest {

    @Test
    void copy() {
        List<Shape> shapes = new ArrayList<>();

        Circle circle = new Circle();

        circle.x = 10;
        circle.y = 10;
        circle.color = "blue";

        circle.radius = 30;

        var copy = (Circle) circle.copy();

        shapes.add(copy);

        assertEquals(circle.x, copy.x);
        assertEquals(circle.y, copy.y);
        assertEquals(circle.color, copy.color);
        assertEquals(circle.radius, copy.radius);

        assertNotEquals(circle, copy);
    }
}