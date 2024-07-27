package patterns.structural.facade.facade.impl;

import patterns.structural.facade.facade.Facade;
import patterns.structural.facade.subsystem.Inventory;
import patterns.structural.facade.subsystem.Payment;
import patterns.structural.facade.subsystem.Shipping;

public class Order implements Facade {
    private final Inventory inventory;
    private final Payment payment;
    private final Shipping shipping;

    public Order() {
        this.inventory = new Inventory();
        this.payment = new Payment();
        this.shipping = new Shipping();
    }

    @Override
    public boolean process(String order) {
        if (order.isBlank()) {
            return false;
        }
        if (!inventory.isAvailable(order)) {
            return false;
        }
        if (!payment.process(order)) {
            return false;
        }
        shipping.process(order);

        return true;
    }
}
