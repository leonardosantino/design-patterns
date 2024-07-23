package patterns.behavioral.mediator.components;

import lombok.Data;

@Data
public class Order {
    private String id;
    private String product;
    private double amount;

    public Order(String id, String product, double amount) {
        this.id = id;
        this.product = product;
        this.amount = amount;
    }
}
