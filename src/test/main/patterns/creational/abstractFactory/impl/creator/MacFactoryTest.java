package main.patterns.creational.abstractFactory.impl.creator;

import patterns.creational.abstractFactory.creator.GUIFactory;
import patterns.creational.abstractFactory.impl.creator.MacFactory;
import patterns.creational.abstractFactory.impl.enums.ButtonType;
import patterns.creational.abstractFactory.impl.enums.CheckBoxType;
import patterns.creational.abstractFactory.impl.product.button.MacButton;
import patterns.creational.abstractFactory.impl.product.checkbox.MacCheckbox;
import patterns.creational.abstractFactory.product.button.Button;
import patterns.creational.abstractFactory.product.checkbox.CheckBox;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertInstanceOf;

class MacFactoryTest {

    @Test
    void createButton() {
        GUIFactory factory = new MacFactory();
        Button button = factory.createButton();

        assertInstanceOf(MacButton.class, button);
        assertEquals(ButtonType.MAC, button.render());
    }

    @Test
    void createCheckBox() {
        GUIFactory factory = new MacFactory();
        CheckBox checkBox = factory.createCheckBox();

        assertInstanceOf(MacCheckbox.class, checkBox);
        assertEquals(CheckBoxType.MAC, checkBox.render());
    }
}