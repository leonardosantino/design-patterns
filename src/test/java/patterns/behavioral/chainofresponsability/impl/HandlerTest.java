package patterns.behavioral.chainofresponsability.impl;

import org.junit.jupiter.api.Test;
import patterns.behavioral.chainofresponsability.impl.data.Obj;

import static org.junit.jupiter.api.Assertions.assertEquals;

class HandlerTest {

    @Test
    void handle() {
        InventoryHandler inventoryHandler = new InventoryHandler();
        DiscountHandler discountHandler = new DiscountHandler();
        PaymentHandler paymentHandler = new PaymentHandler();

        inventoryHandler.setNext(discountHandler);
        discountHandler.setNext(paymentHandler);

        var actual = inventoryHandler.handle(new Obj());

        assertEquals("10", actual.getInventory());
        assertEquals("20%", actual.getDiscount());
        assertEquals("30", actual.getPayment());
    }
}
