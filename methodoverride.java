
/*
Method overriding (Runtime Polymorphism), Abstract class and 
Abstract method, Inheritance, interfaces: 
Write a java program to calculate the area of a rectangle, a square and a circle. 
Create an abstract class 'Shape' with three abstract methods namely 
rectangleArea() taking two parameters, squareArea() and circleArea() taking 
one parameter each. 
Now create another class ‘Area’ containing all the three methods 
rectangleArea(), squareArea() and circleArea() for printing the area of 
rectangle, square and circle respectively. Create an object of class Area and 
call all the three methods. 
(Use Runtime Polymorphism) 
*/

abstract class Shape{
    abstract double rectangleArea(double x, double y); //abstract methods 
    abstract double squareArea(double side);
    abstract double circleArea(double r);
}

class Area extends Shape{ //dont forget to extend 
    @Override
    public double rectangleArea(double x,double y){
        return x*y;
    }
    @Override
    public double squareArea(double side){
        return side*side;
    }
    @Override
    public double circleArea(double r){
        return Math.PI * r * r;
    }
}

public class methodoverride {
    public static void main(String[] args) {
        Shape s = new Area();
        System.out.println(s.rectangleArea(4.4, 3.3));
        System.out.println(s.squareArea(4.5));
        System.out.println(s.circleArea(9));
    }
}
