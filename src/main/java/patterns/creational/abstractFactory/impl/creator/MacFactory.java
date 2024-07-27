package patterns.creational.abstractFactory.impl.creator;

import patterns.creational.abstractFactory.creator.GUIFactory;
import patterns.creational.abstractFactory.impl.product.button.MacButton;
import patterns.creational.abstractFactory.impl.product.checkbox.MacCheckbox;
import patterns.creational.abstractFactory.product.button.Button;
import patterns.creational.abstractFactory.product.checkbox.CheckBox;

public class MacFactory implements GUIFactory {
    @Override
    public Button createButton() {
        return new MacButton();
    }

    @Override
    public CheckBox createCheckBox() {
        return new MacCheckbox();
    }
}
