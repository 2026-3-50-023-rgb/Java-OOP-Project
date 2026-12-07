package com.freshsip;

public abstract class Juice {

    private int id;
    private String name;
    private double price;

    public Juice(int id, String name, double price) {
        this.id = id;
        this.name = name;
        this.price = price;
    }

    public abstract String getCategory();

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }

    public static String formatMoney(double amount) {
        return "Tk " + String.format("%.2f", amount);
    }

    @Override
    public String toString() {
        return name + " (" + getCategory() + ") - " + formatMoney(price);
    }
}
