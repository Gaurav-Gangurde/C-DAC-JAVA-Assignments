import com.example.shapes.Circle;

public class ShapeTest {
    public static void main(String[] args) {
        Circle circle = new Circle(5.0);
        System.out.println("Testing Circle with radius 5.0:");
        System.out.println("Area: " + circle.calculateArea());
    }
}
