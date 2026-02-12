package com.sdet.oop;

/**
 * Base Class: Account
 * This class demonstrates the OOPs concept of inheritance and method overriding
 */
public abstract class Account {
    protected double balance;
    protected String accountNumber;
    protected String accountHolder;
    protected double interestRate;

    // Constructor
    public Account(String accountNumber, String accountHolder, double balance, double interestRate) {
        this.accountNumber = accountNumber;
        this.accountHolder = accountHolder;
        this.balance = balance;
        this.interestRate = interestRate;
    }

    // Method to calculate interest
    public double calculateInterest() {
        return balance * interestRate / 100;
    }

    // Method to add interest to account
    public void addInterestToAccount() {
        double interest = calculateInterest();
        balance = balance + interest;
        System.out.println("Interest added: $" + interest);
        System.out.println("Updated balance: $" + balance);
    }

    // Getters and Setters
    public double getBalance() {
        return balance;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public void setAccountNumber(String accountNumber) {
        this.accountNumber = accountNumber;
    }

    public String getAccountHolder() {
        return accountHolder;
    }

    public void setAccountHolder(String accountHolder) {
        this.accountHolder = accountHolder;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public void setInterestRate(double interestRate) {
        this.interestRate = interestRate;
    }

    // Abstract method for display
    public abstract void displayAccount();

    // Method to withdraw
    public boolean withdraw(double amount) {
        if (amount <= balance) {
            balance -= amount;
            System.out.println("Amount withdrawn: $" + amount);
            System.out.println("Remaining balance: $" + balance);
            return true;
        } else {
            System.out.println("Insufficient balance!");
            return false;
        }
    }

    // Method to deposit
    public void deposit(double amount) {
        balance += amount;
        System.out.println("Amount deposited: $" + amount);
        System.out.println("Updated balance: $" + balance);
    }
}
