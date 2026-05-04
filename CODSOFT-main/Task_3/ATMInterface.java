package Task_3;

import java.util.Scanner;

/*

 * ---------------------------------------------------------------
 *  ATM MACHINE SIMULATION 
 *  Author: Priya Dharshini (Intern Project)
 *  Date: April 2026
 *  Description:
 *     A simple ATM simulation program demonstrating OOP in Java.
 *     Includes classes for ATM and BankAccount, method-based design,
 *     user validation, and interactive menu-driven interface.
 * ---------------------------------------------------------------
 */

// Class representing a user's bank account
class BankAccount {
    private double balance;

    // Constructor to initialize account with a starting balance
    public BankAccount(double initialBalance) {
        if (initialBalance >= 0)
            this.balance = initialBalance;
        else
            this.balance = 0;
    }

    // Deposit method
    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.printf(" Successfully deposited ₹%.2f%n", amount);
        } else {
            System.out.println(" Deposit amount must be positive.");
        }
    }

    // Withdraw method
    public void withdraw(double amount) {
        if (amount <= 0) {
            System.out.println(" Withdrawal amount must be greater than zero.");
        } else if (amount > balance) {
            System.out.println(" Insufficient balance! Transaction failed.");
        } else {
            balance -= amount;
            System.out.printf(" Rupees %.2f withdrawn successfully.%n", amount);
        }
    }

    // Check balance
    public double getBalance() {
        return balance;
    }
}

// Class representing the ATM interface
class ATM {
    private BankAccount account;
    private Scanner scanner;

    // Constructor connecting ATM with a bank account
    public ATM(BankAccount account) {
        this.account = account;
        this.scanner = new Scanner(System.in);
    }

    // Display ATM menu
    public void displayMenu() {
        int choice;
        do {
            System.out.println("\n ---------------- ATM INTERFACE ----------------");
            System.out.println("1. Check Balance");
            System.out.println("2. Deposit Money");
            System.out.println("3. Withdraw Money");
            System.out.println("4. Exit");
            System.out.println("------------------------------------------------");
            System.out.print("Enter your choice (1-4): ");

            // Input validation
            while (!scanner.hasNextInt()) {
                System.out.print(" Invalid input! Please enter a number (1-4): ");
                scanner.next();
            }

            choice = scanner.nextInt();
            handleUserChoice(choice);

        } while (choice != 4);

        System.out.println("\n Thank you for using Sree Varsha's ATM! Have a great day!");
    }

    // Handle user selections
    private void handleUserChoice(int choice) {
        switch (choice) {
            case 1:
                System.out.printf(" Your current balance is: %.2f%n Rupees." , account.getBalance());
                break;

            case 2:
                System.out.print("Enter amount to deposit: Rupees  ");
                double depositAmount = getValidAmount();
                account.deposit(depositAmount);
                break;

            case 3:
                System.out.print("Enter amount to withdraw: Rupees  ");
                double withdrawAmount = getValidAmount();
                account.withdraw(withdrawAmount);
                break;

            case 4:
                System.out.println(" Exiting ATM... Please take your card.");
                break;

            default:
                System.out.println(" Invalid choice! Please try again.");
        }
    }

    // Validate money input
    private double getValidAmount() {
        while (!scanner.hasNextDouble()) {
            System.out.print(" Invalid input! Please enter a valid amount: Rupees  ");
            scanner.next();
        }
        return scanner.nextDouble();
    }
}

// Main class
public class ATMInterface {
    public static void main(String[] args) {
        System.out.println(" Welcome to Sree Varsha's ATM Machine Simulation ");
        Scanner input = new Scanner(System.in);

        // Step 1: Initialize account with starting balance
        System.out.print("Enter your initial balance to begin (in rupees): ");
        double initialBalance = input.nextDouble();

        // Create BankAccount object
        BankAccount userAccount = new BankAccount(initialBalance);

        // Step 2: Create ATM interface
        ATM atm = new ATM(userAccount);

        // Step 3: Display menu
        atm.displayMenu();

        input.close();
    }
}
