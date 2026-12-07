package com.freshsip;

public class Smoothie extends Juice {

    public Smoothie(int id, String name, double price) {
        super(id, name, price);
    }

    @Override
    public String getCategory() {
        return "Smoothie";
    }
}
