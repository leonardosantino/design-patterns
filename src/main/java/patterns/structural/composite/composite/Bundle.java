package patterns.structural.composite.composite;

import patterns.structural.composite.component.Component;

import java.util.ArrayList;
import java.util.List;

public class Bundle implements Component {
    private final List<Component> components = new ArrayList<>();

    public void add(Component component) {
        components.add(component);
    }

    public void remove(Component component) {
        components.remove(component);
    }

    @Override
    public double getPrice() {
        return components.stream().mapToDouble(Component::getPrice).sum();
    }
}
