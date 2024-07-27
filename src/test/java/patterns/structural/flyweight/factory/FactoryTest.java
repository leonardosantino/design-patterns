package patterns.structural.flyweight.factory;

import org.junit.jupiter.api.Test;
import patterns.structural.flyweight.flyweight.Product;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;

class FactoryTest {

    @Test
    void getProduct() {
        var tvSamsung = new Product(1, "Tv", "Smart tv Samsung", 2000);
        var tvLG = new Product(2, "Tv", "Smart tv LG", 2000);
        var tvSony = new Product(2, "Tv", "Smart tv LG", 2000);

        var one = Factory.getProduct(tvSamsung);
        var two = Factory.getProduct(tvSamsung);
        var three = Factory.getProduct(tvLG);

        assertEquals(one, two);
        assertNotEquals(three, tvSony);
    }
}