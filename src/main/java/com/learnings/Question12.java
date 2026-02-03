package com.learnings;

import java.util.Scanner;

public class Question12 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        /*Find the average test scores for each student in the class and there are 4 tests.*/
        System.out.println("Enter the number of student : ");
        int student_num = sc.nextInt();

        int total_num =0;

        for(int i=1;i<student_num+1;i++){
            System.out.println("Enter the "+i+" student number:");
            for(int j=1; j<5; j++)
            {
                System.out.println("Enter the " +j+ " test score: ");
                total_num += sc.nextInt();

            }
            System.out.println("average:"+total_num/4);

        }
    }
}
