package patterns.creational.factoryMethod.impl.creator;

import patterns.creational.factoryMethod.creator.Creator;
import patterns.creational.factoryMethod.impl.product.WinButton;
import patterns.creational.factoryMethod.product.Product;

public class WinDialog extends Creator {

    @Override
    public Product createButton() {
        return new WinButton();
    }
}
