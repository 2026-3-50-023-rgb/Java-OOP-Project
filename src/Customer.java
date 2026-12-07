package com.freshsip;

public class Customer {

    private String name;
    private String phone;

    public Customer(String name, String phone) throws InvalidOrderException {
        name = name.trim().replaceAll("\\s+", " ");
        phone = phone.trim();

        if (name.isEmpty()) {
            throw new InvalidOrderException("Customer name cannot be empty.");
        }
        if (phone.isEmpty()) {
            throw new InvalidOrderException("Phone number cannot be empty.");
        }
        if (!phone.matches("[0-9+\\- ]{7,15}")) {
            throw new InvalidOrderException(
                    "Phone number must be 7-15 characters (digits, +, - or spaces only).");
        }

        this.name = name;
        this.phone = phone;
    }

    public String getName() {
        return name;
    }

    public String getPhone() {
        return phone;
    }
}
