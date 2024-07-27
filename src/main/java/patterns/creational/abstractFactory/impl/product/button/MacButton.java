package patterns.creational.abstractFactory.impl.product.button;

import patterns.creational.abstractFactory.impl.enums.ButtonType;
import patterns.creational.abstractFactory.product.button.Button;

public class MacButton implements Button {
    @Override
    public ButtonType render() {
        return ButtonType.MAC;
    }
}
