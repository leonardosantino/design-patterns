package patterns.creational.prototype.impl;

import org.junit.jupiter.api.Test;
import patterns.creational.prototype.proto.Shape;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class RectangleTest {

    @Test
    void testCopy() {
        List<Shape> shapes = new ArrayList<>();

        Rectangle rectangle = new Rectangle();

        rectangle.x = 10;
        rectangle.y = 20;
        rectangle.color = "red";

        rectangle.width = 10;
        rectangle.height = 20;

        var copy = rectangle.copy();

        shapes.add(copy);

        assertEquals(rectangle.x, copy.x);
        assertEquals(rectangle.y, copy.y);
        assertEquals(rectangle.color, copy.color);

        assertNotEquals(rectangle, copy);
    }
}