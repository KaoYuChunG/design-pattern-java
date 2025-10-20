package com.worldline.interview.iterator.order;

import com.worldline.interview.iterator.Collection;
import com.worldline.interview.iterator.Item;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class OrderCollection implements Collection {
    private final List<Order> orders = new ArrayList<>();
    @Override
    public void addItem(Item item) {
        orders.add((Order) item);
    }

    @Override
    public Iterator<Order> createIterator() {
        return new OrderIterator(orders);
    }

    @Override
    public int size() {
        return orders.size();
    }
}
