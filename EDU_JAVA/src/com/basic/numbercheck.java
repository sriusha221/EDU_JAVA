package com.basic;

import java.util.Scanner;

public class numbercheck {

	public static void main(String[] args) {

	  Scanner sc = new Scanner(System.in);
         
       System.out.print("Enter a number: ");
         int num = sc.nextInt();
 
         if (num > 0) {   // Positive numbers
           if (num % 2 == 0) {
                 System.out.println("Positive Even Number");
             } else {
                 System.out.println("Positive Odd Number");
             }
         } 
         else if (num < 0) {   // Negative numbers
             if (num % 2 == 0) {
                System.out.println("Negative Even Number");
         
           } else {
                System.out.println("Negative Odd Number");
             }
        } 
         else {
            System.out.println("Number is Zero");
         }
 
         sc.close();
    }
 
 
}