package com.leydisystems.storep.classes;

// Parent class
public class Product {
    protected String name;
    protected double price;

    public Product(String name, double price) {
        this.name = name;
        this.price = price;
    }

    // Method to override
    public double calculateFinalPrice() {
        return price;
    }

    public String showInfo() {
        return "Product: " + name +
                "\nFinal Price: $" + calculateFinalPrice();
    }
}
