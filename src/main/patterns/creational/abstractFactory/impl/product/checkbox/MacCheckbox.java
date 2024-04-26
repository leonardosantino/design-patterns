package patterns.creational.abstractFactory.impl.product.checkbox;

import patterns.creational.abstractFactory.impl.enums.CheckBoxType;
import patterns.creational.abstractFactory.product.checkbox.CheckBox;

public class MacCheckbox implements CheckBox {
    @Override
    public CheckBoxType render() {
        return CheckBoxType.MAC;
    }
}
