package main.patterns.creational.factoryMethod.impl.creator;

import patterns.creational.factoryMethod.creator.Creator;
import patterns.creational.factoryMethod.impl.creator.WinDialog;
import patterns.creational.factoryMethod.impl.enums.ActionType;
import patterns.creational.factoryMethod.impl.product.WinButton;
import patterns.creational.factoryMethod.product.Product;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertInstanceOf;

class WinDialogTest {

    @Test
    void createButton() {
        Creator dialog = new WinDialog();
        Product button = dialog.createButton();

        assertInstanceOf(WinButton.class, button);
        assertEquals(ActionType.WIN, button.Onclick());
    }
}
