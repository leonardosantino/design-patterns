package patterns.creational.abstractFactory.creator;

import patterns.creational.abstractFactory.product.button.Button;
import patterns.creational.abstractFactory.product.checkbox.CheckBox;

public interface GUIFactory {
    Button createButton();
    CheckBox createCheckBox();
}
