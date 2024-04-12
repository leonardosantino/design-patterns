package test.main.patterns.creational.factoryMethod.impl.creator;

import main.patterns.creational.factoryMethod.creator.Creator;
import main.patterns.creational.factoryMethod.impl.creator.WindowsDialog;
import main.patterns.creational.factoryMethod.impl.enums.Action;
import main.patterns.creational.factoryMethod.impl.product.WindowsButton;
import main.patterns.creational.factoryMethod.product.Product;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertInstanceOf;

class WindowsDialogTest {

    @Test
    void createButton() {
        Creator dialog = new WindowsDialog();
        Product button = dialog.createButton();

        assertInstanceOf(WindowsButton.class, button);
        assertEquals(Action.WINDOWNS_BUTTON, button.Onclick());
    }
}
