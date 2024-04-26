package main.patterns.creational.abstractFactory.impl.creator;

import patterns.creational.abstractFactory.creator.GUIFactory;
import patterns.creational.abstractFactory.impl.creator.WinFactory;
import patterns.creational.abstractFactory.impl.enums.ButtonType;
import patterns.creational.abstractFactory.impl.enums.CheckBoxType;
import patterns.creational.abstractFactory.impl.product.button.WinButton;
import patterns.creational.abstractFactory.impl.product.checkbox.WinCheckbox;
import patterns.creational.abstractFactory.product.button.Button;
import patterns.creational.abstractFactory.product.checkbox.CheckBox;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertInstanceOf;

class WinFactoryTest {

    @Test
    void createButton() {
        GUIFactory factory = new WinFactory();
        Button button = factory.createButton();


        assertInstanceOf(WinButton.class, button);
        assertEquals(ButtonType.WIN, button.render());
    }

    @Test
    void createCheckBox() {
        GUIFactory factory = new WinFactory();
        CheckBox checkBox = factory.createCheckBox();


        assertInstanceOf(WinCheckbox.class, checkBox);
        assertEquals(CheckBoxType.WIN, checkBox.render());
    }
}