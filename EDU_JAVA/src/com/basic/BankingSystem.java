package com.basic;
import java.util.Scanner;
public class BankingSystem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        double balance = 1000; // initial balance
        int choice;

         {
            System.out.println("\n===== ATM MENU =====");
            System.out.println("1. Deposit");
            System.out.println("2. Withdraw");
            System.out.println("3. Check Balance");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");

            choice = sc.nextInt();

            switch (choice) {

                case 1: // Deposit
                    System.out.print("Enter amount to deposit: ");
                    double deposit = sc.nextDouble();

                    if (deposit > 0) {
                        balance = balance + deposit;
                        System.out.println("Deposit Successful!");
                        System.out.println("Updated Balance: " + balance);
                    } else {
                        System.out.println("Invalid deposit amount!");
                    }
                    break;

                case 2: // Withdraw
                    System.out.print("Enter amount to withdraw: ");
                    double withdraw = sc.nextDouble();

                    if (withdraw <= 0) {
                        System.out.println("Invalid amount!");
                    } 
                    else if (withdraw > balance) {
                        System.out.println("Insufficient balance!");
                    } 
                    else {
                        balance = balance - withdraw;
                        System.out.println("Withdraw Successful!");
                        System.out.println("Remaining Balance: " + balance);
                    }
                    break;

                case 3: // Check balance
                    if (balance > 0) {
                        System.out.println("Current Balance: " + balance);
                    } else {
                        System.out.println("Your account is empty.");
                    }
                    break;

                case 4: // Exit
                    System.out.println("Thank you! Visit again.");
                    break;

                default:
                    System.out.println("Invalid choice! Please try again.");
            }

        } 
        sc.close();
    }
}