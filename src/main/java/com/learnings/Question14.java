package com.learnings;

import java.util.Scanner;

public class Question14 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter your earning:");
        int earning = sc.nextInt();
        System.out.println("Enter your credit score:");
        int score = sc.nextInt();
        if(earning>=25000 && score>=700)
        {
            System.out.println("Your credit is approved.");
        }
        else
        {
            System.out.println("sorry.");
        }
    }
}
