package patterns.behavioral.interator.impl;

import org.junit.jupiter.api.Test;
import patterns.behavioral.interator.interator.Iterator;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class ItemCollectionTest {

    @Test
    void createIterator() {
        ItemCollection collection = new ItemCollection();

        collection.add("Tv");
        collection.add("Smartphone");
        collection.add("Notebook");

        Iterator<String> iterator = collection.createIterator();

        var hasNextTrue = iterator.hasNext();
        assertTrue(hasNextTrue);

        var itemOne = iterator.next();
        assertEquals("Tv", itemOne);

        var itemTwo = iterator.next();
        assertEquals("Smartphone", itemTwo);

        var itemThree = iterator.next();
        assertEquals("Notebook", itemThree);

        var hasNextFalse = iterator.hasNext();
        assertFalse(hasNextFalse);
    }
}