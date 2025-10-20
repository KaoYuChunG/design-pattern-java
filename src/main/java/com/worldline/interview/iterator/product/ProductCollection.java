package com.worldline.interview.iterator.product;

import com.worldline.interview.iterator.Collection;
import com.worldline.interview.iterator.Item;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class ProductCollection implements Collection {
    private final List<Product> products = new ArrayList<>();
    @Override
    public void addItem(Item item) {
        products.add((Product) item);
    }

    @Override
    public Iterator<Product> createIterator() {
        return new ProductIterator(products);
    }

    @Override
    public int size() {
        return products.size();
    }
}
