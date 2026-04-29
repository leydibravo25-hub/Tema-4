package com.leydisystems.vehiclep.classes;

// Child class Car
public class Car extends Vehicle{
    private int doors;

    public Car(String brand, int speed, int doors) {
        super(brand, speed);
        this.doors = doors;
    }

    // Override method (polymorphism)
    @Override
    public String showInfo() {
        return super.showInfo() + "\nDoors: " + doors;
    }
}
