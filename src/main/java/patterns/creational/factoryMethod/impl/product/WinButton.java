package patterns.creational.factoryMethod.impl.product;

import patterns.creational.factoryMethod.impl.enums.ActionType;
import patterns.creational.factoryMethod.product.Product;

public class WinButton implements Product {

    @Override
    public ActionType Onclick() {
        return ActionType.WIN;
    }
}
