package com.worldline.interview.iterator.product;

import java.util.Iterator;
import java.util.List;

public class ProductIterator implements Iterator<Product> {
    private final List<Product> products;
    private int position = 0;
    public ProductIterator(List<Product> products) {
        this.products = products;
    }
    @Override
    public boolean hasNext() {
        return position < products.size();
    }

    @Override
    public Product next() {
        return products.get(position++);
    }
}
