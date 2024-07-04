package patterns.structural.composite.leaf;

import lombok.Data;
import patterns.structural.composite.component.Component;

@Data
public class Product implements Component {
    private final String name;
    private final String description;
    private final double price;

    public Product(String name, String description, double price) {
        this.name = name;
        this.description = description;
        this.price = price;
    }

    @Override
    public double getPrice() {
        return price;
    }
}
