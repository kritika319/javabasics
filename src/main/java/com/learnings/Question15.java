package com.learnings;
class Rectangle{
    double length;
    double breadth;
    double area()
    {
      return   length*breadth;
    }
}
public class Question15 {
    public static void main(String[] args) {
        Rectangle room1 = new Rectangle();
        room1.length = 15;
        room1.breadth=10;
        Rectangle room2 = new Rectangle();
        room2.length=15;
        room2.breadth=15;
        double totalarea = room1.area()+room2.area();
        System.out.println("The total area of room is "+totalarea);
    }
    }


