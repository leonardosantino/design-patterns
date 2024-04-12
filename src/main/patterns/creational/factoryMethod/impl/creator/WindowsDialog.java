package main.patterns.creational.factoryMethod.impl.creator;

import main.patterns.creational.factoryMethod.creator.Creator;
import main.patterns.creational.factoryMethod.impl.product.WindowsButton;
import main.patterns.creational.factoryMethod.product.Product;

public class WindowsDialog extends Creator {

    @Override
    public Product createButton() {
        return new WindowsButton();
    }
}
