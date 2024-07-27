package patterns.behavioral.command.impl;

import patterns.behavioral.command.command.Command;
import patterns.behavioral.command.receiver.Cart;

public class RemoveItemCommand implements Command {
    private final Cart cart;
    private final String item;

    public RemoveItemCommand(Cart cart, String item) {
        this.cart = cart;
        this.item = item;
    }

    public void execute() {
        cart.remove(item);
    }

    public void undo() {
        cart.add(item);
    }
}
