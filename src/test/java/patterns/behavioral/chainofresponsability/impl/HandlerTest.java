package patterns.behavioral.chainofresponsability.impl;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class HandlerTest {

    @Test
    void handle() {
        InventoryHandler inventoryHandler = new InventoryHandler();
        DiscountHandler discountHandler = new DiscountHandler();
        PaymentHandler paymentHandler = new PaymentHandler();

        inventoryHandler.setNext(discountHandler);
        discountHandler.setNext(paymentHandler);

        var actual = inventoryHandler.handle("obj");

        var expected = "Inventory -> Discount -> Payment -> finish";

        assertEquals(expected, actual);
    }
}