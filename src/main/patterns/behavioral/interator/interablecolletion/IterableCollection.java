package patterns.behavioral.interator.interablecolletion;

import patterns.behavioral.interator.interator.Iterator;

public interface IterableCollection<T> {
    Iterator<T> createIterator();
}
