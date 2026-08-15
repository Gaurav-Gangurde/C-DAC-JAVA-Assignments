public class Abs_Q1_Rectangle extends Abs_Q1_Shape {
    double length, width;
    public Abs_Q1_Rectangle(double length, double width) { this.length = length; this.width = width; }
    
    @Override
    public double area() { return length * width; }
}
