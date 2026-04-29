package com.leydisystems.bankp.classes;

// Parent class
public class Account {
    protected String owner;
    protected double balance;

    public Account(String owner, double balance) {
        this.owner = owner;
        this.balance = balance;
    }

    // Method to override
    public double calculateBalance() {
        return balance;
    }

    public String showInfo() {
        return "Owner: " + owner +
                "\nFinal Balance: $" + calculateBalance();
    }
}
