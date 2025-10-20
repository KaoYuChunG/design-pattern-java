package com.worldline.interview.iterator;

import java.util.Iterator;

public interface Collection {
    void addItem(Item item);

    Iterator createIterator();

    int size();
}
