public class Abs_Q6_Circle implements Abs_Q6_Colorful {
    double radius;
    public Abs_Q6_Circle(double radius) { this.radius = radius; }
    
    public void draw() { System.out.println("Drawing a circle"); }
    public double calculateArea() { return Math.PI * radius * radius; }
    public void fillColor(String color) { System.out.println("Filling circle with color: " + color); }
}
