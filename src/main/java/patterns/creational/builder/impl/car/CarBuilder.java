package patterns.creational.builder.impl.car;

import patterns.creational.builder.creator.Builder;
import patterns.creational.builder.product.Car;

public class CarBuilder implements Builder {
    private final Car car;

    public CarBuilder() {
        this.car = new Car();
    }

    @Override
    public CarBuilder setSeats(Integer seats) {
        car.seats = seats;
        return this;
    }

    @Override
    public CarBuilder setEngine(String engine) {
        car.engine = engine;
        return this;
    }

    @Override
    public CarBuilder setTripComputer(String tripComputer) {
        car.tripComputer = tripComputer;
        return this;
    }

    @Override
    public CarBuilder setGPS(String gps) {
        car.gps = gps;
        return this;
    }

    @Override
    public Car build() {
        return car;
    }
}
