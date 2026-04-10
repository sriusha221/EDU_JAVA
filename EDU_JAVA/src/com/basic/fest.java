package com.basic;

import java.util.Scanner;

public class fest {
   public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter festival name:");
        String festival = sc.nextLine();
 
 
       switch (festival.toLowerCase()) {

           case "diwali":{
                System.out.println("2 days in november  ");
               break;
			}
            case "sankranti":{
                System.out.println(" 4 days in january ");
                break;
			}
            case "dasara":{
                System.out.println("5 days in october ");
                break;
			}
            case "christmas":{
                System.out.println(" 1 day in march ");
                break;
			}
            case "ramzan":{
                System.out.println(" 1 day in feb ");
                break;
			}
            default:
                System.out.println("No holiday information available");
        }

        sc.close();
    }
}