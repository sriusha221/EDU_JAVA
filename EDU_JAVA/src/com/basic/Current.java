package com.basic;

import java.util.Scanner;

public class Current {   

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter units: ");
        int units = sc.nextInt();

        double bill = 0;

        if (units <= 100) {
            bill = units * 1;
        } 
        else if (units <= 200) {
            bill = 100 * 1 + (units - 100) * 2;
        } 
        else if (units <= 300) {
            bill = 100 * 1 + 100 * 2 + (units - 200) * 3;
        } 
        else if (units <= 400) {
            bill = 100 * 1 + 100 * 2 + 100 * 3 + (units - 300) * 4;
        } 
        else {
            bill = 100 * 1 + 100 * 2 + 100 * 3 + 100 * 4 + (units - 400) * 6;
        }

        System.out.println("Total Electricity Bill = ₹" + bill);

        sc.close();
    }
}