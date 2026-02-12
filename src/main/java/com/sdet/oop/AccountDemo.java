package com.sdet.oop;

/**
 * Demo class to showcase Java OOPs concepts
 * Demonstrates inheritance and method overriding
 */
public class AccountDemo {
    public static void main(String[] args) {
        System.out.println("============================================");
        System.out.println("   JAVA OOPS CONCEPTS - ACCOUNT MANAGEMENT   ");
        System.out.println("============================================\n");

        // Create Savings Account
        System.out.println("1. SAVINGS ACCOUNT OPERATIONS:");
        System.out.println("--------------------------------");
        SavingsAccount savingsAccount = new SavingsAccount(
            "SAV001",
            "John Doe",
            5000,
            4.5,
            1000,
            5
        );

        savingsAccount.displayAccount();
        savingsAccount.deposit(2000);
        savingsAccount.addInterestToAccount();
        savingsAccount.withdraw(500);
        savingsAccount.withdraw(400);
        savingsAccount.withdraw(300);

        System.out.println("\n2. CURRENT ACCOUNT OPERATIONS:");
        System.out.println("--------------------------------");
        // Create Current Account
        CurrentAccount currentAccount = new CurrentAccount(
            "CUR001",
            "Jane Smith",
            10000,
            2.0,
            5000,
            2.5
        );

        currentAccount.displayAccount();
        currentAccount.deposit(3000);
        currentAccount.addInterestToAccount();
        currentAccount.withdraw(8000);
        currentAccount.withdraw(5000);

        System.out.println("\n3. ACCOUNT INTEREST COMPARISON:");
        System.out.println("--------------------------------");
        System.out.println("Savings Account Interest: $" + savingsAccount.calculateInterest());
        System.out.println("Current Account Interest: $" + currentAccount.calculateInterest());

        System.out.println("\n============================================");
        System.out.println("      DEMO COMPLETED SUCCESSFULLY");
        System.out.println("============================================");
    }
}
