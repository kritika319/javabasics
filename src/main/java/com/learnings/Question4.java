package com.learnings;

import java.util.Scanner;

public class Question4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("How many sales did you make this week?");
        int sales = sc.nextInt();
        if(sales >= 10){
            System.out.println("Congratulation!!");
        }
        else
        {
            int due = 10 - sales;
            System.out.println("You are " + due + " sales short.");
        }
    }
}
