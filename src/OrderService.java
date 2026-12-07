package com.freshsip;

import java.io.IOException;
import java.util.ArrayList;

public class OrderService {

    private FileManager fileManager = new FileManager();

    public double placeOrder(String name, String phone, ArrayList<OrderItem> cart)
            throws InvalidOrderException, IOException {

        if (cart.isEmpty()) {
            throw new InvalidOrderException("Order cannot be empty.");
        }

        Customer customer = new Customer(name, phone);
        Order order = new Order(customer);
        for (OrderItem item : cart) {
            order.addItem(item);
        }

        fileManager.saveOrder(order);
        cart.clear();
        return order.calculateTotal();
    }
}
