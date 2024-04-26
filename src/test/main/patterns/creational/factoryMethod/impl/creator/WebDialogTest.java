package main.patterns.creational.factoryMethod.impl.creator;

import patterns.creational.factoryMethod.creator.Creator;
import patterns.creational.factoryMethod.impl.creator.WebDialog;
import patterns.creational.factoryMethod.impl.enums.ActionType;
import patterns.creational.factoryMethod.impl.product.HTMLButton;
import patterns.creational.factoryMethod.product.Product;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertInstanceOf;

class WebDialogTest {

    @Test
    void createButton() {
        Creator dialog = new WebDialog();
        Product button = dialog.createButton();

        assertInstanceOf(HTMLButton.class, button);
        assertEquals(ActionType.WEB, button.Onclick());
    }
}
