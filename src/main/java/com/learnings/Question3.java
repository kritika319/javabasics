package com.learnings;

import java.util.Scanner;

public class Question3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("How many sales did you make this week?");
        int a = sc.nextInt();
        int basicSalary = 1000;
        int bonus = 250;
        if(a<10) {
            System.out.println("Your salary is $" + basicSalary);
        }
        if(a>=10)
        {
            int sum = basicSalary+bonus;
            System.out.println("You earned $"+sum);
        }

    }
}
