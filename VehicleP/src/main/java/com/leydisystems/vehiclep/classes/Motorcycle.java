package com.leydisystems.vehiclep.classes;

// Child class Motorcycle
public class Motorcycle extends Vehicle{

    private String type;

    public Motorcycle(String brand, int speed, String type) {
        super(brand, speed);
        this.type = type;
    }

    // Override method
    @Override
    public String showInfo() {
        return super.showInfo() + "\nType: " + type;
    }
}
