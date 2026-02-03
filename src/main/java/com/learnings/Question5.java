package com.learnings;

import java.util.Scanner;

public class Question5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter your salary:");
        int salary = sc.nextInt();
        if (salary >= 30000)
        {
            System.out.println("How many years have you been working at your current company?");
            int year = sc.nextInt();
            if(year >= 2){
                System.out.println("congratulation loan has been passed.");
            }
            else
            {
                System.out.println("sorry can't pass the loan.");
            }
        }
        else {
            System.out.println("sorry can't pass the loan.");
        }
    }
}
