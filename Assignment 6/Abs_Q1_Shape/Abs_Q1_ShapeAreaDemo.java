// Abstraction - Problem 1: Create an abstract class Shape with an abstract method double area().
// Then, create two subclasses, Circle and Rectangle, that extend Shape and provide implementations
// for the area method. Write a main method to create instances of Circle and Rectangle, and display their areas.
public class Abs_Q1_ShapeAreaDemo {
    public static void main(String[] args) {
        Abs_Q1_Circle c = new Abs_Q1_Circle(5);
        Abs_Q1_Rectangle r = new Abs_Q1_Rectangle(4, 6);
        System.out.println("Circle Area: " + c.area());
        System.out.println("Rectangle Area: " + r.area());
    }
}
