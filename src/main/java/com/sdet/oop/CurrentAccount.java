package com.sdet.oop;

/**
 * Derived Class: CurrentAccount
 * Extends Account class with specific features for current accounts
 * Implements overridden methods
 */
public class CurrentAccount extends Account {
    private double overdraftLimit;
    private double overdraftChargePercentage;
    private boolean isOverdrawn;

    // Constructor
    public CurrentAccount(String accountNumber, String accountHolder, double balance, 
                         double interestRate, double overdraftLimit, double overdraftChargePercentage) {
        super(accountNumber, accountHolder, balance, interestRate);
        this.overdraftLimit = overdraftLimit;
        this.overdraftChargePercentage = overdraftChargePercentage;
        this.isOverdrawn = false;
    }

    // Overridden method to calculate interest for current account
    @Override
    public double calculateInterest() {
        // Current accounts have lower interest rates (may be zero)
        double calculatedInterest = 0;
        if (balance > 0) {
            calculatedInterest = super.calculateInterest();
        }
        System.out.println("Current Account Interest Calculation: Limited Interest");
        return calculatedInterest;
    }

    // Overridden withdraw method with overdraft facility
    @Override
    public boolean withdraw(double amount) {
        double totalAvailable = balance + overdraftLimit;

        if (amount <= totalAvailable) {
            if (amount <= balance) {
                // Normal withdrawal
                balance -= amount;
                isOverdrawn = false;
                System.out.println("Amount withdrawn: $" + amount);
                System.out.println("Current balance: $" + balance);
            } else {
                // Overdraft withdrawal
                double overdraftAmount = amount - balance;
                double overdraftCharge = overdraftAmount * (overdraftChargePercentage / 100);
                balance = balance - amount - overdraftCharge;
                isOverdrawn = true;
                System.out.println("Amount withdrawn: $" + amount);
                System.out.println("Overdraft used: $" + overdraftAmount);
                System.out.println("Overdraft charge: $" + overdraftCharge);
                System.out.println("Current balance: $" + balance);
            }
            return true;
        } else {
            System.out.println("Total withdrawal amount exceeds available balance and overdraft limit!");
            return false;
        }
    }

    // Display account details
    @Override
    public void displayAccount() {
        System.out.println("\n===== CURRENT ACCOUNT =====");
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Account Holder: " + accountHolder);
        System.out.println("Balance: $" + balance);
        System.out.println("Interest Rate: " + interestRate + "%");
        System.out.println("Overdraft Limit: $" + overdraftLimit);
        System.out.println("Overdraft Charge: " + overdraftChargePercentage + "%");
        System.out.println("Overdraft Status: " + (isOverdrawn ? "OVERDRAWN" : "NOT OVERDRAWN"));
        System.out.println("=============================\n");
    }

    // Getters and Setters
    public double getOverdraftLimit() {
        return overdraftLimit;
    }

    public void setOverdraftLimit(double overdraftLimit) {
        this.overdraftLimit = overdraftLimit;
    }

    public double getOverdraftChargePercentage() {
        return overdraftChargePercentage;
    }

    public void setOverdraftChargePercentage(double overdraftChargePercentage) {
        this.overdraftChargePercentage = overdraftChargePercentage;
    }

    public boolean isOverdrawn() {
        return isOverdrawn;
    }
}
