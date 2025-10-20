package com.worldline.interview.iterator.customer;

import java.util.Iterator;
import java.util.List;

public class CustomerIterator implements Iterator<Customer> {
    private final List<Customer> customers;
    private int index = 0;

    public CustomerIterator(List<Customer> customers) {
        this.customers = customers;
    }
    @Override
    public boolean hasNext() {
        return index < customers.size();
    }

    @Override
    public Customer next() {
        return customers.get(index++);
    }
}
