package com.worldline.interview.iterator.customer;

import com.worldline.interview.iterator.Collection;
import com.worldline.interview.iterator.Item;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class CustomerCollection implements Collection {
    private final List<Customer> customers = new ArrayList<>();

    @Override
    public void addItem(Item item) {
        customers.add((Customer) item);
    }

    @Override
    public Iterator<Customer> createIterator() {
        return new CustomerIterator(customers);
    }

    @Override
    public int size() {
        return customers.size();
    }
}
