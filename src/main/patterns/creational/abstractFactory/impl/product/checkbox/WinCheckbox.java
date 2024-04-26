package patterns.creational.abstractFactory.impl.product.checkbox;

import patterns.creational.abstractFactory.impl.enums.CheckBoxType;
import patterns.creational.abstractFactory.product.checkbox.CheckBox;

public class WinCheckbox implements CheckBox {
    @Override
    public CheckBoxType render() {
        return CheckBoxType.WIN;
    }
}
