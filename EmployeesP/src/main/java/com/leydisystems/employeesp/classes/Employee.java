package com.leydisystems.employeesp.classes;

// Parent class
public class Employee {
    protected String name;

    public Employee(String name) {
        this.name = name;
    }

    // Method to override
    public double calculateSalary() {
        return 0;
    }

    public String showInfo() {
        return "Name: " + name + "\nSalary: $" + calculateSalary();
    }
}
