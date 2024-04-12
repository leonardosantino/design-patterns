package test.main.patterns.creational.factoryMethod.impl.creator;

import main.patterns.creational.factoryMethod.creator.Creator;
import main.patterns.creational.factoryMethod.impl.creator.WebDialog;
import main.patterns.creational.factoryMethod.impl.enums.Action;
import main.patterns.creational.factoryMethod.impl.product.HTMLButton;
import main.patterns.creational.factoryMethod.product.Product;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertInstanceOf;

class WebDialogTest {

    @Test
    void createButton() {
        Creator dialog = new WebDialog();
        Product button = dialog.createButton();

        assertInstanceOf(HTMLButton.class, button);
        assertEquals(Action.HTML_BUTTON, button.Onclick());
    }
}
