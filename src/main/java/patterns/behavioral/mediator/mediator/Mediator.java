package patterns.behavioral.mediator.mediator;


import patterns.behavioral.mediator.components.Order;

public interface Mediator {
    String process(Order order);
}
