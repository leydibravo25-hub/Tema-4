package com.leydisystems.bankp.classes;

// Savings account
public class SavingsAccount extends Account{
    public SavingsAccount(String owner, double balance) {
        super(owner, balance);
    }

    // Adds 10% interest
    @Override
    public double calculateBalance() {
        return balance * 1.10;
    }
}
