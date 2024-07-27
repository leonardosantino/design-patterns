package patterns.behavioral.command.invoker;

import org.junit.jupiter.api.Test;
import patterns.behavioral.command.command.Command;
import patterns.behavioral.command.impl.AddItemCommand;
import patterns.behavioral.command.impl.RemoveItemCommand;
import patterns.behavioral.command.receiver.Cart;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class CommandInvokerTest {

    @Test
    void execute() {
        Cart cart = new Cart();

        Command addSmartPhone = new AddItemCommand(cart, "Smartphone");
        Command addTv = new AddItemCommand(cart, "Tv");
        Command removeTv = new RemoveItemCommand(cart, "Tv");

        CommandInvoker invoker = new CommandInvoker();

        invoker.execute(addSmartPhone);

        assertEquals(1, cart.getItems().size());
        assertTrue(cart.getItems().contains("Smartphone"));

        invoker.undo();
        assertEquals(0, cart.getItems().size());

        invoker.execute(addTv);
        assertEquals(1, cart.getItems().size());
        assertTrue(cart.getItems().contains("Tv"));

        invoker.execute(removeTv);
        assertEquals(0, cart.getItems().size());

        invoker.undo();
        assertEquals(1, cart.getItems().size());
        assertTrue(cart.getItems().contains("Tv"));
    }
}