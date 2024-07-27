package patterns.behavioral.interator.impl;

import patterns.behavioral.interator.interablecolletion.IterableCollection;
import patterns.behavioral.interator.interator.Iterator;

import java.util.ArrayList;
import java.util.List;

public class ItemCollection implements IterableCollection<String> {
    private final List<String> items = new ArrayList<>();

    @Override
    public Iterator<String> createIterator() {
        return new ItemIterator(items);
    }

    public void add(String item) {
        items.add(item);
    }

    public void remove(String item) {
        items.remove(item);
    }
}
