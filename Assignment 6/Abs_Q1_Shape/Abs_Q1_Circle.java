public class Abs_Q1_Circle extends Abs_Q1_Shape {
    double radius;
    public Abs_Q1_Circle(double radius) { this.radius = radius; }
    
    @Override
    public double area() { return Math.PI * radius * radius; }
}
