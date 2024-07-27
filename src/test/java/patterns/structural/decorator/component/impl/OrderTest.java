package patterns.structural.decorator.component.impl;

import org.junit.jupiter.api.Test;
import patterns.structural.decorator.decorator.impl.Discount;
import patterns.structural.decorator.decorator.impl.Shipping;

import static org.junit.jupiter.api.Assertions.assertEquals;

class OrderTest {

    @Test
    void getPrice() {
        var order = new Order(100.0);

        var discount = new Discount(order);
        discount.setCupom(10.0);

        var shipping = new Shipping(discount);
        shipping.setTax(5.0);

        var total = shipping.getPrice();

        assertEquals(95.0, total);
    }
}