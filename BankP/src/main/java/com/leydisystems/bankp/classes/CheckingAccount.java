package com.leydisystems.bankp.classes;

// Checking account
public class CheckingAccount extends Account{
    public CheckingAccount(String owner, double balance) {
        super(owner, balance);
    }

    // Subtracts fee
    @Override
    public double calculateBalance() {
        return balance - 50;
    }
}
