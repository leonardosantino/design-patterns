package patterns.creational.builder.impl.car;

import org.junit.jupiter.api.Test;
import patterns.creational.builder.creator.Builder;
import patterns.creational.builder.product.Car;

import static org.junit.jupiter.api.Assertions.*;

class CarBuilderTest {

    @Test
    void build() {
        Builder builder = new CarBuilder();

        Car car = builder.setSeats(2).setEngine("V8").setTripComputer("Yes").setGPS("Yes").build();

        assertEquals(2, car.seats);
        assertEquals("V8", car.engine);
        assertEquals("Yes", car.tripComputer);
        assertEquals("Yes", car.gps);
    }

    @Test
    void buildEmpty() {
        Builder builder = new CarBuilder();

        Car car = builder.build();

        assertNull(car.seats);
        assertNull(car.engine);
        assertNull(car.tripComputer);
        assertNull(car.gps);
    }
}