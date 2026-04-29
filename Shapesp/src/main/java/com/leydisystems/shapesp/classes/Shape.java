package com.leydisystems.shapesp.classes;

// Parent class
public class Shape {
    // Method to override
    public double calculateArea() {
        return 0;
    }

    public String showResult() {
        return "Area: " + calculateArea();
    }
}
