package patterns.behavioral.observer.subject;

import patterns.behavioral.observer.subscriber.Observer;

import java.util.ArrayList;
import java.util.List;

public class Subject {
    private final List<Observer> observers = new ArrayList<>();
    private String state;

    public void setState(String state) {
        this.state = state;
        update();

    }

    public void add(Observer observer) {
        observers.add(observer);
    }

    public void remove(Observer observer) {
        observers.remove(observer);
    }

    public void update() {
        observers.forEach(observer -> observer.update(state));
    }
}
