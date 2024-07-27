package patterns.creational.factoryMethod.impl.creator;

import patterns.creational.factoryMethod.creator.Creator;
import patterns.creational.factoryMethod.impl.product.HTMLButton;
import patterns.creational.factoryMethod.product.Product;

public class WebDialog extends Creator {

    @Override
    public Product createButton() {
        return new HTMLButton();
    }
}
