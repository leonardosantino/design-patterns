package patterns.structural.flyweight.factory;

import patterns.structural.flyweight.flyweight.Product;

import java.util.HashMap;
import java.util.Map;

public class Factory {
    private static final Map<Integer, Product> products = new HashMap<>();

    public static Product getProduct(Product product) {
        if (!products.containsKey(product.getId())) {
            products.put(product.getId(), product);
        }
        return products.get(product.getId());
    }
}
