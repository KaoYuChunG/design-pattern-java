package com.worldline.interview.iterator.order;

import com.worldline.interview.iterator.Item;

public class Order implements Item {
    private final String id;
    private final double totalAmount;

    public Order(String orderId, double totalAmount) {
        this.id = orderId;
        this.totalAmount = totalAmount;
    }
    @Override
    public String getId() {
        return id;
    }

    public double getTotalAmount() {
        return totalAmount;
    }
}
