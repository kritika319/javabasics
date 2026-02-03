package com.learnings;

import java.util.Scanner;

public class Question07 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the food you want to eat:");
        String items =sc.nextLine().trim().toUpperCase();
        switch (items)
        {
            case "PIZZA":
                System.out.println("Price = 300");
                break;
            case "BURGER":
                System.out.println("Price=150");
                break;
            case "MOMO":
                System.out.println("Price = 200");
                break;
            default:
                System.out.println("food item not available.");

        }
    }
}
