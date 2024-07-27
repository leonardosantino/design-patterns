package patterns.structural.composite.composite;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import patterns.structural.composite.leaf.Product;

import static org.junit.jupiter.api.Assertions.assertEquals;

class BundleTest {

    @Test
    @DisplayName("Should get price")
    void getPrice() {
        var notebook = new Product("Notebook", "Notebook Dell", 3000);
        var tv = new Product("Tv", "Smart Tv Sony", 2000);
        var smartphone = new Product("Smartphone", "Smartphone Samsung", 1000);

        var bundle = new Bundle();
        var box = new Bundle();

        bundle.add(tv);
        bundle.add(smartphone);
        bundle.add(notebook);

        box.add(smartphone);
        box.add(smartphone);

        bundle.add(box);

        assertEquals(8000, bundle.getPrice());

        bundle.remove(box);

        assertEquals(6000, bundle.getPrice());
    }

}