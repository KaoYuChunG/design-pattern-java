package com.worldline.interview.iterator.customer;

import com.worldline.interview.iterator.Item;

public class Customer implements Item {
    private final String id;
    private final String name;

    public Customer(String customerId, String name) {
        this.id = customerId;
        this.name = name;
    }
    @Override
    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }
}
