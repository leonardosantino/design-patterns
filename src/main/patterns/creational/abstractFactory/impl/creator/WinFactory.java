package patterns.creational.abstractFactory.impl.creator;

import patterns.creational.abstractFactory.creator.GUIFactory;
import patterns.creational.abstractFactory.impl.product.button.WinButton;
import patterns.creational.abstractFactory.impl.product.checkbox.WinCheckbox;
import patterns.creational.abstractFactory.product.button.Button;
import patterns.creational.abstractFactory.product.checkbox.CheckBox;

public class WinFactory implements GUIFactory {
    @Override
    public Button createButton() {
        return new WinButton();
    }

    @Override
    public CheckBox createCheckBox() {
        return new WinCheckbox();
    }
}
