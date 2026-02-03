package com.learnings;
import java.util.Scanner;
public class Question8 {
    public static void main(String[] args) {
       /*Each store employee makes $15 an hour.
        Write a program that allows a manager to enter the number of weekly hours worked for each employee,
         and calculate their pay. Do not allow for overtime(the employee should not exceed 40hr per week).
        */
       Scanner sc = new Scanner(System.in);
       int rate = 15;
       System.out.println("How many hour did your employee work today?");
       int hour = sc.nextInt();

       while(hour>40) {
           System.out.println("You are overworking.");
           hour = sc.nextInt();
       }
        System.out.println("Your pay is $" + hour * rate);

          }
    }

