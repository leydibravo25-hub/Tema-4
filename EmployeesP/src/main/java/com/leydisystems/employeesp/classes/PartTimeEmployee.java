package com.leydisystems.employeesp.classes;

// Part-time employee
public class PartTimeEmployee extends Employee{
    private int hours;
    private double rate;

    public PartTimeEmployee(String name, int hours, double rate) {
        super(name);
        this.hours = hours;
        this.rate = rate;
    }

    @Override
    public double calculateSalary() {
        return hours * rate;
    }
}
