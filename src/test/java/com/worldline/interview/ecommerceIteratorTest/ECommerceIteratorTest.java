package com.worldline.interview.ecommerceIteratorTest;

import com.worldline.interview.iterator.customer.Customer;
import com.worldline.interview.iterator.customer.CustomerCollection;
import com.worldline.interview.iterator.order.Order;
import com.worldline.interview.iterator.order.OrderCollection;
import com.worldline.interview.iterator.product.Product;
import com.worldline.interview.iterator.product.ProductCollection;
import org.junit.Test;

import java.util.Iterator;

import static org.junit.Assert.assertEquals;

public class ECommerceIteratorTest {
    @Test
    public void testProductIterator() {
        ProductCollection collection = new ProductCollection();
        collection.addItem(new Product("P001", "Laptop"));
        collection.addItem(new Product("P002", "Phone"));

        Iterator<Product> iterator = collection.createIterator();

        StringBuilder result = new StringBuilder();
        while (iterator.hasNext()) {
            result.append(iterator.next().getName()).append(" ");
        }

        assertEquals("Laptop Phone ", result.toString());
    }

    @Test
    public void testOrderIterator() {
        OrderCollection orderCollection = new OrderCollection();
        orderCollection.addItem(new Order("O001", 120.5));
        orderCollection.addItem(new Order("O002", 300.0));

        Iterator<Order> iterator = orderCollection.createIterator();

        double total = 0;
        while (iterator.hasNext()) {
            total += iterator.next().getTotalAmount();
        }

        assertEquals(420.5, total, 0.00001);
    }

    @Test
    public void testCustomerIterator() {
        CustomerCollection customerCollection = new CustomerCollection();
        customerCollection.addItem(new Customer("C001", "Alice"));
        customerCollection.addItem(new Customer("C002", "Bob"));

        Iterator<Customer> iterator = customerCollection.createIterator();

        StringBuilder names = new StringBuilder();
        while (iterator.hasNext()) {
            names.append(iterator.next().getName()).append(" ");
        }

        assertEquals("Alice Bob ", names.toString());
    }
}
