package com.sdet.oop;

/**
 * Derived Class: SavingsAccount
 * Extends Account class with specific features for savings accounts
 * Implements overridden methods
 */
public class SavingsAccount extends Account {
    private double minimumBalance;
    private int monthlyWithdrawalLimit;
    private int currentMonthlyWithdrawals;

    // Constructor
    public SavingsAccount(String accountNumber, String accountHolder, double balance, 
                         double interestRate, double minimumBalance, int monthlyWithdrawalLimit) {
        super(accountNumber, accountHolder, balance, interestRate);
        this.minimumBalance = minimumBalance;
        this.monthlyWithdrawalLimit = monthlyWithdrawalLimit;
        this.currentMonthlyWithdrawals = 0;
    }

    // Overridden method to calculate interest for savings account
    @Override
    public double calculateInterest() {
        // Savings accounts have higher interest rates
        double calculatedInterest = super.calculateInterest();
        System.out.println("Savings Account Interest Calculation: Balance * Rate");
        return calculatedInterest;
    }

    // Overridden withdraw method with withdrawal limit check
    @Override
    public boolean withdraw(double amount) {
        if (currentMonthlyWithdrawals >= monthlyWithdrawalLimit) {
            System.out.println("Monthly withdrawal limit (" + monthlyWithdrawalLimit + ") reached!");
            return false;
        }

        if ((balance - amount) < minimumBalance) {
            System.out.println("Cannot withdraw! Minimum balance of $" + minimumBalance + " must be maintained.");
            return false;
        }

        if (super.withdraw(amount)) {
            currentMonthlyWithdrawals++;
            System.out.println("Withdrawals this month: " + currentMonthlyWithdrawals);
            return true;
        }
        return false;
    }

    // Reset monthly withdrawals
    public void resetMonthlyWithdrawals() {
        currentMonthlyWithdrawals = 0;
        System.out.println("Monthly withdrawals reset.");
    }

    // Display account details
    @Override
    public void displayAccount() {
        System.out.println("\n===== SAVINGS ACCOUNT =====");
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Account Holder: " + accountHolder);
        System.out.println("Balance: $" + balance);
        System.out.println("Interest Rate: " + interestRate + "%");
        System.out.println("Minimum Balance: $" + minimumBalance);
        System.out.println("Monthly Withdrawal Limit: " + monthlyWithdrawalLimit);
        System.out.println("Current Monthly Withdrawals: " + currentMonthlyWithdrawals);
        System.out.println("============================\n");
    }

    // Getters and Setters
    public double getMinimumBalance() {
        return minimumBalance;
    }

    public void setMinimumBalance(double minimumBalance) {
        this.minimumBalance = minimumBalance;
    }

    public int getMonthlyWithdrawalLimit() {
        return monthlyWithdrawalLimit;
    }

    public void setMonthlyWithdrawalLimit(int monthlyWithdrawalLimit) {
        this.monthlyWithdrawalLimit = monthlyWithdrawalLimit;
    }
}
