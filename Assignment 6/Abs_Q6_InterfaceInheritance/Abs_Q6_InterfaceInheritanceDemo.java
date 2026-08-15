// Abstraction - Problem 6: Interface Inheritance - Create an interface Shape with methods draw() and
// calculateArea(). Create another interface Colorful that extends Shape and adds a method fillColor().
// Implement these interfaces in the class Circle.
public class Abs_Q6_InterfaceInheritanceDemo {
    public static void main(String[] args) {
        Abs_Q6_Circle c = new Abs_Q6_Circle(5);
        c.draw();
        System.out.println("Area: " + c.calculateArea());
        c.fillColor("Red");
    }
}
