package com.learnings;

import java.util.Scanner;

public class QuesNum02 {
    public static void main(String[] args) {
         Scanner sc = new Scanner(System.in);
        System.out.println("How many hours did you work today?");
        int a = sc.nextInt();
        int rate = 200;
        System.out.println("You earned: "+a*rate);



    }
}
