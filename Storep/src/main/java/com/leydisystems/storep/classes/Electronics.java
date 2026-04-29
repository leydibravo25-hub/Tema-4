package com.leydisystems.storep.classes;

// Electronics class
public class Electronics extends Product{
    public Electronics(String name, double price) {
        super(name, price);
    }

    // Adds 15% tax
    @Override
    public double calculateFinalPrice() {
        return price * 1.15;
    }
}
