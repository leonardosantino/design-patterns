package patterns.behavioral.mediator.components;

public class Notification {
    public String confirmation(Order order) {
        return "confirmation";
    }

    public String outOfStock(Order order) {
        return "outOfStock";
    }

    public String paymentFailed(Order order) {
        return "paymentFailed";
    }
}
