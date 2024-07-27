package patterns.behavioral.mediator.impl;

import org.junit.jupiter.api.Test;
import patterns.behavioral.mediator.components.Inventory;
import patterns.behavioral.mediator.components.Notification;
import patterns.behavioral.mediator.components.Order;
import patterns.behavioral.mediator.components.Payment;
import patterns.behavioral.mediator.mediator.Mediator;

import static org.junit.jupiter.api.Assertions.assertEquals;

class MediatorImplTest {

    @Test
    void process() {
        Payment paymentService = new Payment();
        Inventory inventoryService = new Inventory();
        Notification notificationService = new Notification();

        Mediator mediator = new MediatorImpl(paymentService, inventoryService, notificationService);

        var actual = mediator.process(new Order("1", "Laptop", 3));

        assertEquals("confirmation", actual);
    }
}