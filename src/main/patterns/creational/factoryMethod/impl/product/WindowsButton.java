package main.patterns.creational.factoryMethod.impl.product;

import main.patterns.creational.factoryMethod.impl.enums.Action;
import main.patterns.creational.factoryMethod.product.Product;

public class WindowsButton implements Product {

    @Override
    public Action Onclick() {
        return Action.WINDOWNS_BUTTON;
    }
}
