package com.freshsip;

public class FruitJuice extends Juice {

    public FruitJuice(int id, String name, double price) {
        super(id, name, price);
    }

    @Override
    public String getCategory() {
        return "Fruit Juice";
    }
}
