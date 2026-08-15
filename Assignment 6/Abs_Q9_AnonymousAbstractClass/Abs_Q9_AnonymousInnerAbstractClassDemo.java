// Abstraction - Problem 9: Anonymous Inner Class Extending an Abstract Class - Create an abstract
// class Shape with an abstract method draw(). Write a method createShape() in another class that
// uses an anonymous inner class to extend Shape and provides an implementation for the draw() method.
public class Abs_Q9_AnonymousInnerAbstractClassDemo {
    public void createShape() {
        Abs_Q9_Shape shape = new Abs_Q9_Shape() {
            @Override
            public void draw() { System.out.println("Drawing a shape from anonymous inner class"); }
        };
        shape.draw();
    }
    public static void main(String[] args) {
        new Abs_Q9_AnonymousInnerAbstractClassDemo().createShape();
    }
}
