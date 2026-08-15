class Rectangle {
    private double length;
    private double width;

    // Parameterized constructor using 'this' keyword to resolve shadowing
    public Rectangle(double length, double width) {
        this.length = length;
        this.width = width;
    }

    public double calculateArea() {
        return this.length * this.width;
    }

    public double calculatePerimeter() {
        return 2 * (this.length + this.width);
    }
}

public class Q7_RectangleApp {
    public static void main(String[] args) {
        Rectangle rect = new Rectangle(5.5, 3.2);
        
        System.out.println("Rectangle Dimensions:");
        System.out.println("Area: " + rect.calculateArea());
        System.out.println("Perimeter: " + rect.calculatePerimeter());
    }
}
