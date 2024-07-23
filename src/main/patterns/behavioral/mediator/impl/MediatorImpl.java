package patterns.behavioral.mediator.impl;

import patterns.behavioral.mediator.components.Inventory;
import patterns.behavioral.mediator.components.Notification;
import patterns.behavioral.mediator.components.Order;
import patterns.behavioral.mediator.components.Payment;
import patterns.behavioral.mediator.mediator.Mediator;

public class MediatorImpl implements Mediator {
    private final Payment paymentService;
    private final Inventory inventoryService;
    private final Notification notificationService;

    public MediatorImpl(Payment paymentService, Inventory inventoryService, Notification notificationService) {
        this.paymentService = paymentService;
        this.inventoryService = inventoryService;
        this.notificationService = notificationService;
    }

    @Override
    public String process(Order order) {
        if (paymentService.process(order)) {
            if (inventoryService.process(order)) {
                return notificationService.confirmation(order);
            } else {
                return notificationService.outOfStock(order);
            }
        } else {
            return notificationService.paymentFailed(order);
        }
    }
}
