package com.learnings;

import java.util.Scanner;

public class Question7 {
    public static void main(String[] args) {
        Scanner sc = new Scanner (System.in);
        System.out.println("Enter your Grade:");
        String grade = sc.nextLine().trim().toUpperCase();

        switch (grade)
        {

            case "A":
                System.out.println("Excellent");
                break;
            case "B":
                System.out.println("V.Good");
                break;
            case "C":
                System.out.println("Good");
                break;
            case "D":
                System.out.println("You need to improve your grades.");
                break;
            default:
                System.out.println("Enter your grades:");

        }


    }
}
