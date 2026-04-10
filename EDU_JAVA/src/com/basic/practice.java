//write a java program to check whether a number is postive,negitive,or zero 

//package com.basic;
//
//import java.util.Scanner;
//
//public class practice {
//    public static void main(String[] args) {
//        
//        Scanner sc = new Scanner(System.in);
//        
//        System.out.println("Enter the number:");
//        int num = sc.nextInt();
//        
//        if (num > 0) {
//            System.out.println("Positive");
//        } 
//        else if (num < 0) {
//            System.out.println("Negative");
//        } 
//        else {
//            System.out.println("Zero");
//        }
//        
//        sc.close();
//    }
//}
// Input marks and print "Pass" if marks ≥ 35, otherwise "Fail".
//package com.basic;
//
//import java.util.Scanner;
//
//public class practice {
//    public static void main(String[] args) {
//        
//        Scanner sc = new Scanner(System.in);
//        
//        System.out.print("Enter marks: ");
//        int marks = sc.nextInt();
//        
//        if (marks > 35) {
//            System.out.println("Pass");
//        } else {
//            System.out.println("Fail");
//        }
//        
//        sc.close();
//    }
//}


// Grade Calculator
//o Input marks and print grade:
//▪ 90+ → A
//▪ 75–89 → B
//▪ 50–74 → C
//▪ <50 → Fail   
//package com.basic;
//import java.util.Scanner;
//
//public class practice {
//    public static void main(String[] args) {
//        Scanner sc = new Scanner(System.in);
//
//        System.out.print("Enter marks: ");
//        int marks = sc.nextInt();
//
//        if (marks >= 90) {
//            System.out.println("Grade A");
//        } else if (marks >= 75) {
//            System.out.println("Grade B");
//        } else if (marks >= 50) {
//            System.out.println("Grade C");
//        } else {
//            System.out.println("Fail");
//        }
//
//        sc.close(); // good practice
//    }
//}

//8.Leap Year Check
//o Check whether a given year is a leap year or not.
//package com.basic;
//import java.util.Scanner;
//
//public class practice {
//    public static void main(String[] args) {
//        Scanner sc = new Scanner(System.in);
//
//        System.out.print("Enter a year: ");
//        int year = sc.nextInt();
//
//        // Leap year condition
//        if ((year % 4 == 0 && year % 100 != 0) || (year % 400 == 0)) {
//            System.out.println(year + " is a Leap Year");
//        } else {
//            System.out.println(year + " is NOT a Leap Year");
//        }
//
//        sc.close();
//    }
//}

//9.Simple Calculator
//o Take two numbers and an operator (+, -, *, /) and perform the operation using
//switch.

//package com.basic;
//
//import java.util.Scanner;
//
//public class practice {
//    public static void main(String[] args) {
//        Scanner sc = new Scanner(System.in);
//        System.out.println("enter 2 numbers");
//        int a = sc.nextInt();
//        int b = sc.nextInt();
//        char op = sc.next().charAt(0);
//
//        switch(op) {
//            case '+':
//                System.out.println(a + b);
//                break;
//            case '-':
//                System.out.println(a - b);
//                break;
//            case '*':
//                System.out.println(a * b);
//                break;
//            case '/':
//                if (b != 0)
//                    System.out.println(a / b);
//                else
//                    System.out.println("Cannot divide by zero");
//                break;
//            default:
//                System.out.println("Invalid operator");
//        }
//
//        sc.close();
//    }
//}
//Character Type Checker
//• Input a character and check whether it is:
//o Alphabet
//o Digit
//o Special character
package com.basic;

import java.util.Scanner;

public class practice {   // same name as error

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter a character:");
        char ch = sc.next().charAt(0);

        if ((ch >= 'A' && ch <= 'Z') || (ch >= 'a' && ch <= 'z')) {
            System.out.println("Alphabet");
        } 
        else if (ch >= '0' && ch <= '9') {
            System.out.println("Digit");
        } 
        else {
            System.out.println("Special Character");
        }

        sc.close();
    }
}