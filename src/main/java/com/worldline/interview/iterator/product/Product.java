package com.worldline.interview.iterator.product;

import com.worldline.interview.iterator.Item;

public class Product implements Item {
    private final String id;
    private final String name;

    public Product(String id, String name) {
        this.id = id;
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
