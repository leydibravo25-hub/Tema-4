package com.leydisystems.storep.classes;

// Clothing class
public class Clothing extends Product{
    public Clothing(String name, double price) {
        super(name, price);
    }

    // Applies 20% discount
    @Override
    public double calculateFinalPrice() {
        return price * 0.80;
    }
}
