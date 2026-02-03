package com.learnings;

import java.util.Scanner;

public class Question9 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a,b;
        int sum;
        int choice = 1;
        while(choice == 1){
            System.out.println("Enter value of a:");
            a =sc.nextInt();
            System.out.println("Enter value of b:");
            b = sc.nextInt();
            sum = a+b;
            System.out.println("The sum of " +a+" and "+b+" is " +sum);
            System.out.println("Do you want to sum again?");
            choice = sc.nextInt();


        }

    }
}
