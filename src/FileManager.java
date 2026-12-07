package com.freshsip;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class FileManager {

    private static final String FILE_NAME = "orders.txt";

    public void saveOrder(Order order) throws IOException {
        try (FileWriter writer = new FileWriter(FILE_NAME, true)) {
            writer.write("----- FreshSip Order -----\n");
            writer.write("Customer: " + order.getCustomer().getName() + "\n");
            writer.write("Phone: " + order.getCustomer().getPhone() + "\n");

            for (OrderItem item : order.getItems()) {
                writer.write(item + "\n");
            }

            writer.write("Total: " + Juice.formatMoney(order.calculateTotal()) + "\n");
            writer.write("--------------------------\n\n");
        }
    }

    public String readOrders() throws IOException {
        File file = new File(FILE_NAME);
        if (!file.exists()) {
            return "No orders yet.";
        }

        String text = "";
        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = reader.readLine()) != null) {
                text = text + line + "\n";
            }
        }
        return text;
    }
}
