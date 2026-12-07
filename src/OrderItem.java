package com.freshsip;

public class OrderItem {

    private Juice juice;
    private int quantity;

    public OrderItem(Juice juice, int quantity) throws InvalidOrderException {
        if (juice == null) {
            throw new InvalidOrderException("Please select a juice.");
        }
        if (quantity < 1 || quantity > 20) {
            throw new InvalidOrderException("Quantity must be between 1 and 20.");
        }
        this.juice = juice;
        this.quantity = quantity;
    }

    public double getSubtotal() {
        return juice.getPrice() * quantity;
    }

    public Juice getJuice() {
        return juice;
    }

    public int getQuantity() {
        return quantity;
    }

    @Override
    public String toString() {
        return juice.getName() + " x " + quantity + " = " + Juice.formatMoney(getSubtotal());
    }
}
