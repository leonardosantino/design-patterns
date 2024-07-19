package patterns.behavioral.command.receiver;

import java.util.ArrayList;
import java.util.List;

public class Cart {
    private final List<String> items = new ArrayList<>();

    public void add(String item) {
        items.add(item);
    }

    public void remove(String item) {
        items.remove(item);
    }

    public List<String> getItems() {
        return items;
    }
}
