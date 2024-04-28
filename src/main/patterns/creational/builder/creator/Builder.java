package patterns.creational.builder.creator;

import patterns.creational.builder.impl.car.CarBuilder;
import patterns.creational.builder.product.Car;

public interface Builder {
    CarBuilder setSeats(Integer seats);
    CarBuilder setEngine(String engine);
    CarBuilder setTripComputer(String tripComputer);
    CarBuilder setGPS(String gps);
    Car build();
}
