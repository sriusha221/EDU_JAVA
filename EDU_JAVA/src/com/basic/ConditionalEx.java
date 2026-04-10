package com.basic;
import java.util.Scanner;
public class ConditionalEx {

	public static void main(String[] args) {
		
      
		
			Scanner sc=new Scanner(System.in);
			System.out.println("enter a number");
			int num=sc.nextInt();
			
		System.out.println("enter a character:");
			char ch =sc.next().charAt(0);
			
			System.out.println("number is"+num);
		System.out.println("char is "+ch);
		sc.close();
			
}
}