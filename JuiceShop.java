package com.freshsip;

import java.util.ArrayList;

public class JuiceShop {

    private ArrayList<Juice> juices = new ArrayList<>();

    public JuiceShop() {
        juices.add(new FruitJuice(1, "Fresh Orange", 120));
        juices.add(new Smoothie(2, "Mango Smoothie", 180));
        juices.add(new FruitJuice(3, "Watermelon Cooler", 100));
        juices.add(new Smoothie(4, "Berry Blast", 200));
    }

    public ArrayList<Juice> getJuices() {
        return juices;
    }
}
