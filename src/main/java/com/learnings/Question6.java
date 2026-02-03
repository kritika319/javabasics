package com.learnings;

import java.util.Scanner;

public class Question6 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter your test score:");
        int score =sc.nextInt();
        if(score <= 20){
            System.out.println("Your grade is C");
        } else if (score >= 20 && score <= 40) {
            System.out.println("Your grade is B");
        }
        else
        {
            System.out.println("Your grade is A.");
        }
    }
}
