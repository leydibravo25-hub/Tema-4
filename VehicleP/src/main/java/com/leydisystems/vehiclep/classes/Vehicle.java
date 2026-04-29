package com.leydisystems.vehiclep.classes;

public class Vehicle {
    protected String brand;
    protected int speed;

    // Constructor
    public Vehicle(String brand, int speed) {
        this.brand = brand;
        this.speed = speed;
    }

    // Polymorphic method
    public String showInfo() {
        return "Brand: " + brand + "\nSpeed: " + speed;
    }
}
