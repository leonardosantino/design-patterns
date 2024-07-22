package patterns.behavioral.interator.impl;

import patterns.behavioral.interator.interator.Iterator;

import java.util.List;

public class ItemIterator implements Iterator<String> {
    private final List<String> items;
    private int position = 0;

    public ItemIterator(List<String> items) {
        this.items = items;
    }

    @Override
    public boolean hasNext() {
        return position < items.size();
    }

    @Override
    public String next() {
        return items.get(position++);
    }
}
