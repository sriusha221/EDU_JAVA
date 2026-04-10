package com.basic;
import java.util.Scanner;
public class triangle {

	public static void main(String[] args) {
		        Scanner sc = new Scanner(System.in);
		        
		        // Step 1: how many triangles?
		        System.out.print("Enter number of triangles: ");
		        int n = sc.nextInt();

		        // Step 2: loop for multiple inputs
		        for (int i = 1; i <= n; i++) {

		            System.out.println("\nTriangle " + i);
		            System.out.print("Enter three angles: ");

		            int a = sc.nextInt();
		            int b = sc.nextInt();
		            int c = sc.nextInt();

		            // Step 3: check valid input
		            if (a > 0 && b > 0 && c > 0) {

		                if (a + b + c == 180) {

		                    System.out.println("Valid Triangle");

		                    // Angle type
		                    if (a == 90 || b == 90 || c == 90) {
		                        System.out.println("Right Angle Triangle");
		                    } 
		                    else if (a > 90 || b > 90 || c > 90) {
		                        System.out.println("Obtuse Triangle");
		                    } 
		                    else {
		                        System.out.println("Acute Triangle");
		                    }

		                    // Side type (based on equality)
		                    if (a == b && b == c) {
		                        System.out.println("Equilateral Triangle");
		                    } 
		                    else if (a == b || b == c || a == c) {
		                        System.out.println("Isosceles Triangle");
		                    } 
		                    else {
		                        System.out.println("Scalene Triangle");
		                    }

		                } else {
		                    System.out.println("Invalid Triangle (Sum not 180)");
		                }

		            } else {
		                System.out.println("Invalid Input (Angles must be > 0)");
		            }
		        }
	}
}


