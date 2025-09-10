package com.example.utils;

public class BankAccount {

    private double balance;

    public BankAccount() {
        this.balance = 0.0;
    }

    public BankAccount(double initialBalance) {
        this.balance = initialBalance;
    }

    public synchronized void deposit(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Deposit amount must be positive");
        }
        this.balance += amount;
    }

    public synchronized void withdraw(double amount) {
        if (amount > this.balance) {
            throw new IllegalStateException("Insufficient funds");
        }
        if (amount < 0) {
            throw new IllegalArgumentException("Withdraw amount cannot be negative");
        }
        this.balance -= amount;
    }

    public double getBalance() {
        return this.balance;
    }
}
