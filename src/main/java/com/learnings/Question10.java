package com.learnings;

import java.util.Scanner;

public class Question10
{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        /*Write a cashier program that will scan a given number of items and tally the cost.
          Hint: We need to enter the quantity and we have to calculate the sum of each quantity
          by taking the price of each quantity and then print the sum.
          */
        System.out.println("How many items are you buying?");

        int n = sc.nextInt();

        int itemPrice;
        int itemQuantity;

        int sum = 0;

        for (int i = 1; i <= n; i++) {
            System.out.println("Enter item price:");
            itemPrice = sc.nextInt();
            System.out.println("Enter item quantity:");
            itemQuantity = sc.nextInt();
            sum = sum + (itemPrice * itemQuantity);
        }

        System.out.println("Your total cost is: " + sum);
    }

}





