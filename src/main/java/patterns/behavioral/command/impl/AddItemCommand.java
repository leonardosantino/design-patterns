package patterns.behavioral.command.impl;

import patterns.behavioral.command.command.Command;
import patterns.behavioral.command.receiver.Cart;

public class AddItemCommand implements Command {
    private final Cart cart;
    private final String item;

    public AddItemCommand(Cart cart, String item) {
        this.cart = cart;
        this.item = item;
    }

    public void execute() {
        cart.add(item);
    }

    public void undo() {
        cart.remove(item);
    }
}
